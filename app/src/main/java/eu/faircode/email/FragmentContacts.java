package eu.faircode.email;

/*
    This file is part of FairEmail.

    FairEmail is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    FairEmail is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with FairEmail.  If not, see <http://www.gnu.org/licenses/>.

    Copyright 2018-2026 by Marcel Bokhorst (M66B)
*/

import static android.app.Activity.RESULT_OK;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;

import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.mail.Address;
import javax.mail.internet.InternetAddress;

import ezvcard.VCard;
import ezvcard.VCardVersion;
import ezvcard.io.text.VCardReader;
import ezvcard.io.text.VCardWriter;
import ezvcard.property.Email;
import ezvcard.property.FormattedName;
import ezvcard.property.RawProperty;

public class FragmentContacts extends FragmentBase {
    private MaterialButton addContact;
    private MaterialButton accountFilter;
    private View clearAccountFilter;
    private TextView empty;
    private boolean contactsLoaded;

    private Long account = null;
    private String accountName;
    private boolean junk = false;
    private String searching = null;
    private long selected_account;
    private boolean deleting = false;

    private AdapterContact adapter;

    private static final int REQUEST_FILTER = 1;
    private static final int REQUEST_ACCOUNT = 2;
    private static final int REQUEST_IMPORT = 3;
    private static final int REQUEST_EXPORT = 4;
    static final int REQUEST_EDIT_ACCOUNT = 5;
    static final int REQUEST_EDIT_CONTACT = 6;

    private static final String VCF_TYPE = "X-FAIREMAIL-TYPE";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Bundle args = getArguments();
        if (args == null)
            args = new Bundle();

        account = (args.containsKey("account") ? args.getLong("account") : null);
        accountName = args.getString("name");
        junk = args.getBoolean("junk");

        if (savedInstanceState != null) {
            long savedAccount = savedInstanceState.getLong("fair:account", -1L);
            account = (savedAccount < 0L ? null : savedAccount);
            accountName = savedInstanceState.getString("fair:account_name");
            junk = savedInstanceState.getBoolean("fair:junk");
            searching = savedInstanceState.getString("fair:searching");
            selected_account = savedInstanceState.getLong("fair:selected_account");
            deleting = savedInstanceState.getBoolean("fair:deleting");
        }
    }

    @Override
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        setTitle(R.string.menu_contacts);
        setSubtitle(null);
        setHasOptionsMenu(true);

        View view = inflater.inflate(R.layout.fragment_contacts, container, false);
        ViewCompat.setAccessibilityPaneTitle(view, getString(R.string.menu_contacts));

        RecyclerView rvContacts = view.findViewById(R.id.rvContacts);
        rvContacts.setHasFixedSize(true);
        rvContacts.setLayoutManager(new LinearLayoutManager(requireContext()));

        ContentLoadingProgressBar pbWait = view.findViewById(R.id.pbWait);
        addContact = view.findViewById(R.id.contact_add);
        accountFilter = view.findViewById(R.id.contact_account_filter);
        clearAccountFilter = view.findViewById(R.id.contact_account_clear);
        empty = view.findViewById(R.id.contact_empty);
        contactsLoaded = false;

        adapter = new AdapterContact(this, this::updateEmptyMessage);
        rvContacts.setAdapter(adapter);
        adapter.filter(account, junk);
        adapter.search(searching);

        MaterialButtonToggleGroup tabs = view.findViewById(R.id.contact_tabs);
        tabs.check(junk ? R.id.contact_tab_blocked : R.id.contact_tab_people);
        tabs.addOnButtonCheckedListener((group, id, checked) -> {
            if (checked) {
                junk = (id == R.id.contact_tab_blocked);
                updateAccountAndAddActions();
                adapter.filter(account, junk);
            }
        });

        accountFilter.setOnClickListener(v -> onMenuAccount());
        clearAccountFilter.setOnClickListener(v -> setAccountFilter(null, null));
        addContact.setOnClickListener(v -> chooseAccountForNewContact());
        updateAccountAndAddActions();

        TextInputEditText search = view.findViewById(R.id.contact_search_input);
        search.setText(searching);
        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence value, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence value, int start, int before, int count) {
                searching = value.toString();
                adapter.search(searching);
            }

            @Override
            public void afterTextChanged(Editable value) {
            }
        });
        search.setOnEditorActionListener((field, actionId, event) -> {
            if (actionId != EditorInfo.IME_ACTION_SEARCH)
                return false;
            Helper.hideKeyboard(field);
            field.clearFocus();
            return true;
        });

        ItemTouchHelper.Callback touchHelper = new ItemTouchHelper.Callback() {
            @Override
            public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
                return makeMovementFlags(0, ItemTouchHelper.LEFT);
            }

            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onChildDraw(
                    @NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder,
                    float dX, float dY, int actionState, boolean isCurrentlyActive) {
                super.onChildDraw(canvas, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive);

                Context context = getContext();
                if (context == null)
                    return;

                AdapterContact.ViewHolder holder = ((AdapterContact.ViewHolder) viewHolder);
                Rect rect = holder.getItemRect();
                int margin = Helper.dp2pixels(context, 12);
                int size = Helper.dp2pixels(context, 24);

                Drawable d = ContextCompat.getDrawable(context, R.drawable.twotone_delete_forever_24).mutate();
                d.setTint(Helper.resolveColor(context, android.R.attr.textColorSecondary));

                int half = rect.width() / 2;
                if (dX > 0) {
                    // Right swipe
                    if (dX < half)
                        d.setAlpha(Math.round(255 * Math.min(dX / (2 * margin + size), 1.0f)));
                    else
                        d.setAlpha(Math.round(255 * (1.0f - (dX - half) / half)));
                    int padding = (rect.height() - size);
                    d.setBounds(
                            rect.left + margin,
                            rect.top + padding / 2,
                            rect.left + margin + size,
                            rect.top + padding / 2 + size);
                    d.draw(canvas);
                } else if (dX < 0) {
                    // Left swipe
                    if (-dX < half)
                        d.setAlpha(Math.round(255 * Math.min(-dX / (2 * margin + size), 1.0f)));
                    else
                        d.setAlpha(Math.round(255 * (1.0f - (-dX - half) / half)));
                    int padding = (rect.height() - size);
                    d.setBounds(
                            rect.left + rect.width() - size - margin,
                            rect.top + padding / 2,
                            rect.left + rect.width() - margin,
                            rect.top + padding / 2 + size);
                    d.draw(canvas);
                }
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                try {
                    int pos = viewHolder.getAdapterPosition();
                    long id = adapter.getItemId(pos);

                    if (deleting)
                        delete(id);
                    else {
                        adapter.notifyItemChanged(pos);

                        Context context = getContext();
                        if (context == null)
                            return;

                        LayoutInflater inflater = LayoutInflater.from(context);
                        View dview = inflater.inflate(R.layout.dialog_contact_delete, null);
                        CheckBox cbNotAgain = dview.findViewById(R.id.cbNotAgain);

                        new MaterialAlertDialogBuilder(context)
                                .setTitle(R.string.title_delete_contact)
                                .setView(dview)
                                .setPositiveButton(R.string.title_delete, (dialog, which) -> {
                                    deleting = cbNotAgain.isChecked();
                                    delete(id);
                                })
                                .setNegativeButton(android.R.string.cancel, null)
                                .show();
                    }
                } catch (Throwable ex) {
                    Log.e(ex);
                }
            }

            private void delete(long id) {
                Bundle args = new Bundle();
                args.putLong("id", id);

                new SimpleTask<Integer>() {
                    @Override
                    protected Integer onExecute(Context context, Bundle args) throws Throwable {
                        long id = args.getLong("id");

                        DB db = DB.getInstance(context);
                        return db.contact().deleteContact(id);
                    }

                    @Override
                    protected void onExecuted(Bundle args, Integer count) {
                        if (count <= 0 && adapter != null)
                            adapter.notifyDataSetChanged();
                    }

                    @Override
                    protected void onException(Bundle args, Throwable ex) {
                        Log.e(ex);
                        if (adapter != null)
                            adapter.notifyDataSetChanged();
                    }
                }.execute(FragmentContacts.this, args, "contact:delete");
            }
        };

        new ItemTouchHelper(touchHelper).attachToRecyclerView(rvContacts);

        rvContacts.setVisibility(View.INVISIBLE);
        pbWait.setVisibility(View.VISIBLE);
        DB.getInstance(requireContext()).contact().liveContacts(null).observe(getViewLifecycleOwner(), contacts -> {
            List<TupleContactEx> values = (contacts == null ? Collections.emptyList() : contacts);
            if (account != null && TextUtils.isEmpty(accountName)) {
                for (TupleContactEx contact : values) {
                    if (account.equals(contact.account)) {
                        accountName = contact.accountName;
                        updateAccountAndAddActions();
                        break;
                    }
                }
            }

            contactsLoaded = true;
            adapter.set(values);
            pbWait.setVisibility(View.GONE);
            rvContacts.setVisibility(View.VISIBLE);
        });

        Shortcuts.update(requireContext(), getViewLifecycleOwner());
        return view;
    }

    private void updateAccountAndAddActions() {
        int addLabel = junk ? R.string.redesign_contact_add_blocked : R.string.title_insert_contact;
        addContact.setText(addLabel);
        addContact.setIconResource(junk ? R.drawable.twotone_report_24 : R.drawable.twotone_person_add_24);
        if (account == null)
            accountFilter.setText(R.string.redesign_contact_all_accounts);
        else if (TextUtils.isEmpty(accountName))
            accountFilter.setText(R.string.redesign_contact_one_account);
        else
            accountFilter.setText(getString(R.string.redesign_contact_account_filter, accountName));
        clearAccountFilter.setVisibility(account == null ? View.GONE : View.VISIBLE);
    }

    private void updateEmptyMessage() {
        if (!contactsLoaded || adapter == null || empty == null)
            return;

        int message = (TextUtils.getTrimmedLength(searching == null ? "" : searching) > 0
                ? R.string.redesign_contact_no_matches
                : junk ? R.string.redesign_contact_empty_blocked : R.string.redesign_contact_empty);
        empty.setText(message);
        empty.setVisibility(adapter.getItemCount() == 0 ? View.VISIBLE : View.GONE);
    }

    private void chooseAccountForNewContact() {
        if (account != null) {
            onAdd(account);
            return;
        }

        FragmentDialogSelectAccount fragment = new FragmentDialogSelectAccount();
        fragment.setArguments(new Bundle());
        fragment.setTargetFragment(this, REQUEST_EDIT_ACCOUNT);
        fragment.show(getParentFragmentManager(), "contact:account");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        adapter = null;
        empty = null;
        addContact = null;
        accountFilter = null;
        clearAccountFilter = null;
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        outState.putLong("fair:account", account == null ? -1L : account);
        outState.putString("fair:account_name", accountName);
        outState.putBoolean("fair:junk", junk);
        outState.putString("fair:searching", searching);
        outState.putLong("fair:selected_account", selected_account);
        outState.putBoolean("fair:deleting", deleting);
        super.onSaveInstanceState(outState);
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        inflater.inflate(R.menu.menu_contacts, menu);
        super.onCreateOptionsMenu(menu, inflater);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.menu_help) {
            onMenuHelp();
            return true;
        } else if (itemId == R.id.menu_import) {
            onMenuVcard(false);
            return true;
        } else if (itemId == R.id.menu_export) {
            onMenuVcard(true);
            return true;
        } else if (itemId == R.id.menu_delete_all) {
            onMenuDeleteAll();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void onMenuHelp() {
        Helper.viewFAQ(getContext(), 84);
    }

    private void onMenuAccount() {
        FragmentDialogSelectAccount fragment = new FragmentDialogSelectAccount();
        fragment.setArguments(new Bundle());
        fragment.setTargetFragment(this, REQUEST_FILTER);
        fragment.show(getParentFragmentManager(), "contacts:select");
    }

    private void onMenuVcard(boolean export) {
        Bundle args = new Bundle();
        args.putBoolean("export", export);
        if (account == null) {
            FragmentDialogSelectAccount fragment = new FragmentDialogSelectAccount();
            fragment.setArguments(args);
            fragment.setTargetFragment(this, REQUEST_ACCOUNT);
            fragment.show(getParentFragmentManager(), "contacts:vcard");
        } else {
            args.putLong("account", account);
            onAccountSelected(args);
        }
    }

    private void onMenuDeleteAll() {
        Bundle args = new Bundle();
        args.putLong("account", account == null ? -1L : account);
        args.putString("account_name", accountName);
        args.putBoolean("junk", junk);

        FragmentDialogContactDelete fragment = new FragmentDialogContactDelete();
        fragment.setArguments(args);
        fragment.show(getParentFragmentManager(), "contacts:delete");
    }

    private void onAdd(long account) {
        Bundle args = new Bundle();
        args.putInt("type", junk ? EntityContact.TYPE_JUNK : EntityContact.TYPE_TO);
        args.putLong("account", account);

        FragmentDialogContactEdit fragment = new FragmentDialogContactEdit();
        fragment.setArguments(args);
        fragment.setTargetFragment(this, REQUEST_EDIT_CONTACT);
        fragment.show(getParentFragmentManager(), "contacts:add");
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        try {
            switch (requestCode) {
                case REQUEST_FILTER:
                    if (resultCode == RESULT_OK && data != null)
                        onAccountFilter(data.getBundleExtra("args"));
                    break;
                case REQUEST_ACCOUNT:
                    if (resultCode == RESULT_OK && data != null)
                        onAccountSelected(data.getBundleExtra("args"));
                    break;
                case REQUEST_IMPORT:
                    if (resultCode == RESULT_OK && data != null)
                        handleImport(data);
                    break;
                case REQUEST_EXPORT:
                    if (resultCode == RESULT_OK && data != null)
                        handleExport(data);
                    break;
                case REQUEST_EDIT_ACCOUNT:
                    if (resultCode == RESULT_OK && data != null)
                        onAdd(data.getBundleExtra("args").getLong("account"));
                    break;
                case REQUEST_EDIT_CONTACT:
                    if (resultCode == RESULT_OK && data != null)
                        onEditContact(data.getBundleExtra("args"));
                    break;
            }
        } catch (Throwable ex) {
            Log.e(ex);
        }
    }

    private void onAccountFilter(Bundle args) {
        setAccountFilter(args.getLong("account"), args.getString("name"));
    }

    private void setAccountFilter(Long account, String name) {
        this.account = account;
        this.accountName = name;
        updateAccountAndAddActions();
        adapter.filter(account, junk);
    }

    private void onAccountSelected(Bundle args) {
        selected_account = args.getLong("account");
        boolean export = args.getBoolean("export");

        final Context context = getContext();
        PackageManager pm = context.getPackageManager();

        if (export) {
            Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
            intent.setType("*/*");
            intent.putExtra(Intent.EXTRA_TITLE, "fairemail.vcf");
            Helper.openAdvanced(context, intent);
            startActivityForResult(Helper.getChooser(context, intent), REQUEST_EXPORT);
        } else {
            Intent open = new Intent(Intent.ACTION_GET_CONTENT);
            open.addCategory(Intent.CATEGORY_OPENABLE);
            open.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            open.setType("*/*");
            if (open.resolveActivity(pm) == null)  // system whitelisted
                Log.unexpectedError(getParentFragmentManager(),
                        new IllegalArgumentException(context.getString(R.string.title_no_saf)), 25);
            else
                startActivityForResult(Helper.getChooser(context, open), REQUEST_IMPORT);
        }
    }

    private void handleImport(Intent data) {
        Uri uri = data.getData();

        Bundle args = new Bundle();
        args.putParcelable("uri", uri);
        args.putLong("account", selected_account);

        new SimpleTask<Void>() {
            private Toast toast = null;

            @Override
            protected void onPreExecute(Bundle args) {
                toast = ToastEx.makeText(getContext(), R.string.title_executing, Toast.LENGTH_LONG);
                toast.show();
            }

            @Override
            protected void onPostExecute(Bundle args) {
                if (toast != null)
                    toast.cancel();
            }

            @Override
            protected Void onExecute(Context context, Bundle args) throws Throwable {
                Uri uri = args.getParcelable("uri");
                long account = args.getLong("account");

                NoStreamException.check(uri, context);

                long now = new Date().getTime();

                EntityLog.log(context, "Importing " + uri +
                        " junk=" + junk + " account=" + account);

                int count = 0;
                ContentResolver resolver = context.getContentResolver();
                InputStream is = resolver.openInputStream(uri);
                if (is == null)
                    throw new FileNotFoundException(uri.toString());
                try (InputStream bis = new BufferedInputStream(is)) {
                    VCardReader reader = new VCardReader(bis);
                    VCard vcard;
                    while ((vcard = reader.readNext()) != null) {
                        Integer type = null;
                        RawProperty xtype = vcard.getExtendedProperty(VCF_TYPE);
                        if (xtype != null)
                            type = Helper.parseInt(xtype.getValue());
                        if (type == null)
                            type = EntityContact.TYPE_TO;

                        List<Email> emails = vcard.getEmails();
                        if (emails == null)
                            continue;

                        FormattedName fn = vcard.getFormattedName();
                        String name = (fn == null ? null : fn.getValue());

                        List<String> categories = new ArrayList<>();
                        if (vcard.getCategories() != null)
                            categories.addAll(vcard.getCategories().getValues());
                        String group = (categories.size() < 1 ? null : categories.get(0));

                        List<Address> addresses = new ArrayList<>();
                        for (Email email : emails) {
                            String address = email.getValue();
                            if (address == null)
                                continue;
                            addresses.add(new InternetAddress(address, name, StandardCharsets.UTF_8.name()));
                        }

                        EntityContact.update(context,
                                account,
                                null,
                                addresses.toArray(new Address[0]),
                                group,
                                type,
                                now);

                        count += addresses.size();
                    }
                }

                Log.i("Imported contacts=" + count);

                return null;
            }

            @Override
            protected void onExecuted(Bundle args, Void data) {
                ToastEx.makeText(getContext(), R.string.title_completed, Toast.LENGTH_LONG).show();
            }

            @Override
            protected void onDestroyed(Bundle args) {
                if (toast != null) {
                    toast.cancel();
                    toast = null;
                }
            }

            @Override
            protected void onException(Bundle args, Throwable ex) {
                if (ex instanceof NoStreamException)
                    ((NoStreamException) ex).report(getActivity());
                else
                    Log.unexpectedError(getParentFragmentManager(), ex);
            }
        }.execute(this, args, "contacts:import");
    }

    private void handleExport(Intent data) {
        Bundle args = new Bundle();
        args.putParcelable("uri", data.getData());
        args.putBoolean("junk", junk);
        args.putLong("account", selected_account);

        new SimpleTask<Void>() {
            private Toast toast = null;

            @Override
            protected void onPreExecute(Bundle args) {
                toast = ToastEx.makeText(getContext(), R.string.title_executing, Toast.LENGTH_LONG);
                toast.show();
            }

            @Override
            protected void onPostExecute(Bundle args) {
                if (toast != null)
                    toast.cancel();
            }

            @Override
            protected Void onExecute(Context context, Bundle args) throws Throwable {
                Uri uri = args.getParcelable("uri");
                boolean junk = args.getBoolean("junk");
                long account = args.getLong("account");

                if (uri == null)
                    throw new FileNotFoundException();

                EntityLog.log(context, "Exporting " + uri +
                        " junk=" + junk + " account=" + account);

                if (!"content".equals(uri.getScheme())) {
                    Log.w("Export uri=" + uri);
                    throw new IllegalArgumentException(context.getString(R.string.title_no_stream));
                }

                List<Integer> types = new ArrayList<>();
                if (junk) {
                    types.add(EntityContact.TYPE_JUNK);
                    types.add(EntityContact.TYPE_NO_JUNK);
                } else {
                    types.add(EntityContact.TYPE_TO);
                    types.add(EntityContact.TYPE_FROM);
                }

                List<VCard> vcards = new ArrayList<>();

                DB db = DB.getInstance(context);
                List<EntityContact> contacts = db.contact().getContacts(account);
                for (EntityContact contact : contacts)
                    if (contact.account.equals(account) &&
                            types.contains(contact.type)) {
                        VCard vcard = new VCard();
                        vcard.addExtendedProperty(VCF_TYPE, Integer.toString(contact.type));
                        vcard.addEmail(contact.email);
                        if (!TextUtils.isEmpty(contact.name))
                            vcard.setFormattedName(contact.name);
                        if (!TextUtils.isEmpty(contact.group))
                            vcard.setCategories(contact.group);
                        vcards.add(vcard);
                    }

                ContentResolver resolver = context.getContentResolver();
                try (OutputStream os = resolver.openOutputStream(uri)) {
                    if (os == null)
                        throw new FileNotFoundException(uri.toString());
                    try (VCardWriter writer = new VCardWriter(os, VCardVersion.V3_0)) {
                        for (VCard vcard : vcards)
                            writer.write(vcard);
                    }
                }

                EntityLog.log(context, "Exported contact=" + vcards.size() + "/" + contacts.size());

                return null;
            }

            @Override
            protected void onExecuted(Bundle args, Void data) {
                ToastEx.makeText(getContext(), R.string.title_completed, Toast.LENGTH_LONG).show();
            }

            @Override
            protected void onDestroyed(Bundle args) {
                if (toast != null) {
                    toast.cancel();
                    toast = null;
                }
            }

            @Override
            protected void onException(Bundle args, Throwable ex) {
                Log.unexpectedError(getParentFragmentManager(), ex);
            }
        }.execute(this, args, "contacts:export");
    }

    private void onEditContact(Bundle args) {
        new SimpleTask<Void>() {
            @Override
            protected Void onExecute(Context context, Bundle args) {
                long id = args.getLong("id");
                long account = args.getLong("account");
                int type = args.getInt("type");
                String email = args.getString("email");
                String name = args.getString("name");
                String group = args.getString("group");

                if (TextUtils.isEmpty(email))
                    throw new IllegalArgumentException(context.getString(R.string.title_no_email));
                if (!Helper.EMAIL_ADDRESS.matcher(email).matches())
                    throw new IllegalArgumentException(context.getString(R.string.title_email_invalid, email));
                if (TextUtils.isEmpty(name))
                    name = null;
                if (TextUtils.isEmpty(group))
                    group = null;

                DB db = DB.getInstance(context);
                try {
                    db.beginTransaction();

                    boolean update = false;
                    EntityContact contact = db.contact().getContact(id);
                    EntityContact existing = db.contact().getContact(account, type, email);

                    if (contact == null) {
                        if (existing == null)
                            contact = new EntityContact();
                        else {
                            update = true;
                            contact = existing;
                        }
                    } else {
                        update = true;
                        if (existing != null && !existing.id.equals(contact.id))
                            db.contact().deleteContact(existing.id);
                    }

                    contact.account = account;
                    contact.type = type;
                    contact.email = email;
                    contact.name = name;
                    contact.group = group;
                    contact.times_contacted = 0;
                    contact.first_contacted = new Date().getTime();
                    contact.last_contacted = contact.first_contacted;

                    if (update)
                        db.contact().updateContact(contact);
                    else
                        contact.id = db.contact().insertContact(contact);

                    db.setTransactionSuccessful();
                } finally {
                    db.endTransaction();
                }
                return null;
            }

            @Override
            protected void onException(Bundle args, Throwable ex) {
                boolean report = !(ex instanceof IllegalArgumentException);
                Log.unexpectedError(getParentFragmentManager(), ex, report);
            }
        }.execute(this, args, "contacts:name");
    }
}
