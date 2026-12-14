package eu.faircode.email;

/*
    This file is part of FairEmail and is licensed under the GNU General Public
    License, version 3 or (at your option) any later version.
*/

import static android.app.Activity.RESULT_OK;
import static eu.faircode.email.EmailService.ENCRYPTION_SSL;
import static eu.faircode.email.EmailService.ENCRYPTION_STARTTLS;
import static eu.faircode.email.ServiceAuthenticator.AUTH_TYPE_GMAIL;
import static eu.faircode.email.ServiceAuthenticator.AUTH_TYPE_PASSWORD;

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Objects;

import javax.mail.AuthenticationFailedException;

public class FragmentDialogGmailAppPassword extends FragmentDialogBase {
    private static final String IMAP_HOST = "imap.gmail.com";
    private static final int IMAP_PORT = 993;
    private static final String SMTP_HOST = "smtp.gmail.com";
    private static final int SMTP_PORT = 465;

    private TextInputLayout passwordLayout;
    private TextInputEditText passwordInput;
    private CheckBox syncAfterReconnect;

    static boolean canReconnect(EntityAccount account) {
        return account != null && account.auth_type == AUTH_TYPE_GMAIL &&
                account.protocol == EntityAccount.TYPE_IMAP && !account.insecure &&
                IMAP_HOST.equalsIgnoreCase(account.host) && account.port == IMAP_PORT &&
                account.encryption == ENCRYPTION_SSL;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        lockOrientation();

        View view = getLayoutInflater().inflate(R.layout.dialog_gmail_app_password, null);
        passwordLayout = view.findViewById(R.id.tilGmailAppPassword);
        passwordInput = view.findViewById(R.id.etGmailAppPassword);
        syncAfterReconnect = view.findViewById(R.id.cbGmailSyncAfterReconnect);
        syncAfterReconnect.setVisibility(requireArguments().getBoolean("sync_disabled") ? View.VISIBLE : View.GONE);
        view.findViewById(R.id.btnGmailPasswordHelp).setOnClickListener(v ->
                Helper.view(v.getContext(), Uri.parse("https://myaccount.google.com/apppasswords"), false));

        return new AlertDialog.Builder(requireContext())
                .setTitle(R.string.material_gmail_use_app_password)
                .setView(view)
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton(R.string.material_gmail_reconnect, null)
                .create();
    }

    @Override
    public void onStart() {
        super.onStart();
        AlertDialog dialog = (AlertDialog) requireDialog();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> reconnect(dialog));
    }

    private void reconnect(AlertDialog dialog) {
        String password = passwordInput.getText().toString().replaceAll("\\s", "");
        if (!password.matches("[A-Za-z0-9]{16}")) {
            passwordLayout.setError(getText(R.string.material_gmail_app_password_format));
            passwordInput.requestFocus();
            return;
        }

        long id = requireArguments().getLong("account");
        boolean enableSync = syncAfterReconnect.getVisibility() == View.VISIBLE && syncAfterReconnect.isChecked();
        Button positive = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
        Button cancel = dialog.getButton(AlertDialog.BUTTON_NEGATIVE);
        new SimpleTask<Void>() {
            @Override
            protected void onPreExecute(Bundle args) {
                passwordLayout.setError(null);
                Helper.hideKeyboard(passwordInput);
                passwordLayout.setEnabled(false);
                syncAfterReconnect.setEnabled(false);
                positive.setEnabled(false);
                cancel.setEnabled(false);
                setCancelable(false);
            }

            @Override
            protected Void onExecute(Context context, Bundle args) throws Throwable {
                DB db = DB.getInstance(context);
                EntityAccount account = db.account().getAccount(id);
                if (!canReconnect(account))
                    throw new IllegalStateException(context.getString(R.string.material_gmail_account_changed));

                try (EmailService imap = new EmailService(context, "imaps", null, ENCRYPTION_SSL,
                        false, false, false, EmailService.PURPOSE_CHECK, false);
                     EmailService smtp = new EmailService(context, "smtps", null, ENCRYPTION_SSL,
                             false, false, false, EmailService.PURPOSE_CHECK, false)) {
                    imap.connect(false, IMAP_HOST, IMAP_PORT, AUTH_TYPE_PASSWORD, null,
                            account.user, password, null, null);
                    smtp.connect(false, SMTP_HOST, SMTP_PORT, AUTH_TYPE_PASSWORD, null,
                            account.user, password, null, null);
                }

                db.beginTransaction();
                try {
                    EntityAccount current = db.account().getAccount(id);
                    if (!canReconnect(current) || !Objects.equals(current.user, account.user) ||
                            !Objects.equals(current.uuid, account.uuid))
                        throw new IllegalStateException(context.getString(R.string.material_gmail_account_changed));

                    db.account().setAccountPassword(id, password, AUTH_TYPE_PASSWORD, null);
                    db.account().setAccountError(id, null);
                    if (enableSync && !current.synchronize)
                        db.account().setAccountSynchronize(id, true);
                    db.identity().reconnectGmailIdentities(id, account.user, SMTP_HOST, password,
                            AUTH_TYPE_GMAIL, AUTH_TYPE_PASSWORD, ENCRYPTION_SSL, ENCRYPTION_STARTTLS);
                    db.setTransactionSuccessful();
                } finally {
                    db.endTransaction();
                }

                FairEmailBackupAgent.dataChanged(context);
                ServiceSynchronize.eval(context, "Gmail app password");
                return null;
            }

            @Override
            protected void onPostExecute(Bundle args) {
                passwordLayout.setEnabled(true);
                syncAfterReconnect.setEnabled(true);
                positive.setEnabled(true);
                cancel.setEnabled(true);
                setCancelable(true);
            }

            @Override
            protected void onExecuted(Bundle args, Void result) {
                ToastEx.makeText(requireContext(), R.string.material_gmail_reconnected, ToastEx.LENGTH_LONG).show();
                sendResult(RESULT_OK);
                dismiss();
            }

            @Override
            protected void onException(Bundle args, Throwable ex) {
                passwordLayout.setError(ex instanceof AuthenticationFailedException
                        ? getText(R.string.material_gmail_app_password_rejected)
                        : new ThrowableWrapper(ex).getSafeMessage());
            }
        }.setLog(false).execute(this, new Bundle(), "account:gmail-password");
    }
}
