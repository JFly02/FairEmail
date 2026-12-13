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

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.PopupMenu;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.color.MaterialColors;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.io.File;
import java.io.IOException;
import java.security.cert.CertificateException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AdapterCertificate extends RecyclerView.Adapter<AdapterCertificate.ViewHolder> {
    private Fragment parentFragment;

    private Context context;
    private LifecycleOwner owner;
    private LayoutInflater inflater;

    private List<EntityCertificate> items = new ArrayList<>();

    private final DateFormat dateFormat;

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnLongClickListener {
        private View view;
        private TextView tvEmail;
        private TextView status;
        private TextView type;
        private View actions;

        private TwoStateOwner powner = new TwoStateOwner(owner, "CertificatePopup");

        ViewHolder(View itemView) {
            super(itemView);

            view = itemView.findViewById(R.id.clItem);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            status = itemView.findViewById(R.id.certificate_status);
            type = itemView.findViewById(R.id.certificate_type);
            actions = itemView.findViewById(R.id.certificate_actions);
        }

        @Override
        public boolean onLongClick(View v) {
            int pos = getBindingAdapterPosition();
            if (pos == RecyclerView.NO_POSITION)
                return false;

            final EntityCertificate certificate = items.get(pos);

            PopupMenuLifecycle popupMenu = new PopupMenuLifecycle(context, powner, v);

            popupMenu.getMenu().add(Menu.NONE, R.string.title_share, 1, R.string.title_share);
            if (!Helper.isPlayStoreInstall())
                popupMenu.getMenu().add(Menu.NONE, R.string.title_analyze, 2, R.string.title_analyze);
            popupMenu.getMenu().add(Menu.NONE, R.string.title_delete, 3, R.string.title_delete);

            popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    int id = item.getItemId();
                    if (id == R.string.title_share) {
                        onActionShare();
                        return true;
                    } else if (id == R.string.title_analyze) {
                        onActionAnalyze();
                        return true;
                    } else if (id == R.string.title_delete) {
                        new MaterialAlertDialogBuilder(context)
                                .setTitle(R.string.redesign_certificate_delete)
                                .setMessage(label(certificate))
                                .setNegativeButton(android.R.string.cancel, null)
                                .setPositiveButton(R.string.title_delete, (dialog, which) -> onActionDelete())
                                .show();
                        return true;
                    }
                    return false;
                }

                private void onActionShare() {
                    Bundle args = new Bundle();
                    args.putLong("id", certificate.id);

                    new SimpleTask<File>() {
                        @Override
                        protected File onExecute(Context context, Bundle args) throws CertificateException, IOException {
                            long id = args.getLong("id");

                            DB db = DB.getInstance(context);
                            EntityCertificate certificate = db.certificate().getCertificate(id);
                            if (certificate == null)
                                return null;

                            File dir = Helper.ensureExists(context, "shared");
                            String name = Helper.sanitizeFilename(certificate.email);
                            File file = new File(dir, name + ".pem");
                            Helper.writeText(file, certificate.getPem());

                            return file;
                        }

                        @Override
                        protected void onExecuted(Bundle args, File file) {
                            if (file == null)
                                return;
                            // application/x-pem-file is generally unsupported
                            Helper.share(context, file, "application/*", file.getName());
                        }

                        @Override
                        protected void onException(Bundle args, Throwable ex) {
                            Log.unexpectedError(parentFragment.getParentFragmentManager(), ex);
                        }
                    }.execute(context, owner, args, "certificate:share");
                }

                private void onActionAnalyze() {
                    Bundle args = new Bundle();
                    args.putLong("id", certificate.id);

                    new SimpleTask<String>() {
                        @Override
                        protected String onExecute(Context context, Bundle args) throws CertificateException, IOException {
                            long id = args.getLong("id");

                            DB db = DB.getInstance(context);
                            EntityCertificate certificate = db.certificate().getCertificate(id);
                            if (certificate == null)
                                return null;

                            return Base64.encodeToString(certificate.getCertificate().getEncoded(), Base64.URL_SAFE);
                        }

                        @Override
                        protected void onExecuted(Bundle args, String cert) {
                            if (cert != null)
                                Helper.view(context, Uri.parse("https://lapo.it/asn1js/#" + cert), true);
                        }

                        @Override
                        protected void onException(Bundle args, Throwable ex) {
                            Log.unexpectedError(parentFragment.getParentFragmentManager(), ex);
                        }
                    }.execute(context, owner, args, "certificate:share");
                }

                private void onActionDelete() {
                    Bundle args = new Bundle();
                    args.putLong("id", certificate.id);

                    new SimpleTask<Void>() {
                        @Override
                        protected Void onExecute(Context context, Bundle args) {
                            long id = args.getLong("id");

                            DB db = DB.getInstance(context);
                            db.certificate().deleteCertificate(id);

                            return null;
                        }

                        @Override
                        protected void onException(Bundle args, Throwable ex) {
                            Log.unexpectedError(parentFragment.getParentFragmentManager(), ex);
                        }
                    }.execute(context, owner, args, "certificate:delete");
                }
            });

            popupMenu.show();

            return true;
        }

        private void wire() {
            view.setOnClickListener(v -> {
                int position = getBindingAdapterPosition();
                if (position != RecyclerView.NO_POSITION)
                    showDetails(items.get(position));
            });
            view.setOnLongClickListener(this);
            actions.setOnClickListener(this::onLongClick);
        }

        private void unwire() {
            view.setOnClickListener(null);
            view.setOnLongClickListener(null);
            actions.setOnClickListener(null);
        }

        private void bindTo(EntityCertificate certificate) {
            tvEmail.setText(label(certificate));
            type.setVisibility(certificate.intermediate ? View.VISIBLE : View.GONE);

            long now = System.currentTimeMillis();
            boolean pending = (certificate.after != null && now <= certificate.after);
            boolean expired = (certificate.before != null && now > certificate.before);
            if (pending)
                status.setText(context.getString(R.string.redesign_certificate_not_yet_valid,
                        dateFormat.format(new Date(certificate.after))));
            else if (expired)
                status.setText(R.string.redesign_certificate_expired);
            else if (certificate.before == null)
                status.setText(R.string.redesign_certificate_dates_unknown);
            else
                status.setText(context.getString(R.string.redesign_certificate_expires,
                        dateFormat.format(new Date(certificate.before))));
            status.setTextColor(MaterialColors.getColor(status, expired || pending
                    ? androidx.appcompat.R.attr.colorError
                    : com.google.android.material.R.attr.colorOnSurfaceVariant));
        }

        private String label(EntityCertificate certificate) {
            if (!TextUtils.isEmpty(certificate.email))
                return certificate.email;
            return (TextUtils.isEmpty(certificate.subject) ? certificate.fingerprint : certificate.subject);
        }

        private void showDetails(EntityCertificate certificate) {
            SpannableStringBuilder details = new SpannableStringBuilder();
            if (certificate.intermediate)
                appendDetail(details, R.string.redesign_certificate_intermediate, null);
            if (certificate.isSelfSigned())
                appendDetail(details, R.string.redesign_certificate_self_signed, null);
            if (!TextUtils.isEmpty(certificate.subject))
                appendDetail(details, R.string.redesign_certificate_subject, certificate.subject);
            String signature = certificate.getSigAlgName();
            if (!TextUtils.isEmpty(signature))
                appendDetail(details, R.string.redesign_certificate_signature, signature);
            List<String> keyUsage = certificate.getKeyUsage();
            if (!keyUsage.isEmpty())
                appendDetail(details, R.string.redesign_certificate_usage, TextUtils.join(", ", keyUsage));
            if (certificate.after != null)
                appendDetail(details, R.string.redesign_certificate_from, dateFormat.format(new Date(certificate.after)));
            if (certificate.before != null)
                appendDetail(details, R.string.redesign_certificate_until, dateFormat.format(new Date(certificate.before)));
            appendDetail(details, R.string.redesign_certificate_fingerprint, certificate.fingerprint);

            AlertDialog dialog = new MaterialAlertDialogBuilder(context)
                    .setTitle(label(certificate))
                    .setMessage(details)
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
            TextView message = dialog.findViewById(android.R.id.message);
            if (message != null)
                message.setTextIsSelectable(true);
        }

        private void appendDetail(SpannableStringBuilder details, int label, String value) {
            if (details.length() > 0)
                details.append("\n\n");
            int start = details.length();
            details.append(context.getText(label));
            details.setSpan(new StyleSpan(Typeface.BOLD), start, details.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            if (!TextUtils.isEmpty(value))
                details.append("\n").append(value);
        }
    }

    AdapterCertificate(Fragment parentFragment) {
        this.parentFragment = parentFragment;
        this.context = parentFragment.getContext();
        this.owner = parentFragment.getViewLifecycleOwner();
        this.inflater = LayoutInflater.from(parentFragment.getContext());

        this.dateFormat = Helper.getDateTimeInstance(context, DateFormat.SHORT, DateFormat.SHORT);

        setHasStableIds(true);

        owner.getLifecycle().addObserver(new LifecycleObserver() {
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void onDestroyed() {
                Log.d(AdapterCertificate.this + " parent destroyed");
                AdapterCertificate.this.parentFragment = null;
                owner.getLifecycle().removeObserver(this);
            }
        });
    }

    public void set(@NonNull List<EntityCertificate> certificates) {
        Log.i("Set certificates=" + certificates.size());

        DiffUtil.DiffResult diff = DiffUtil.calculateDiff(new DiffCallback(items, certificates), false);

        this.items = certificates;

        diff.dispatchUpdatesTo(new ListUpdateCallback() {
            @Override
            public void onInserted(int position, int count) {
                Log.d("Inserted @" + position + " #" + count);
            }

            @Override
            public void onRemoved(int position, int count) {
                Log.d("Removed @" + position + " #" + count);
            }

            @Override
            public void onMoved(int fromPosition, int toPosition) {
                Log.d("Moved " + fromPosition + ">" + toPosition);
            }

            @Override
            public void onChanged(int position, int count, Object payload) {
                Log.d("Changed @" + position + " #" + count);
            }
        });

        try {
            diff.dispatchUpdatesTo(this);
        } catch (Throwable ex) {
            Log.e(ex);
        }
    }

    private static class DiffCallback extends DiffUtil.Callback {
        private List<EntityCertificate> prev = new ArrayList<>();
        private List<EntityCertificate> next = new ArrayList<>();

        DiffCallback(List<EntityCertificate> prev, List<EntityCertificate> next) {
            this.prev.addAll(prev);
            this.next.addAll(next);
        }

        @Override
        public int getOldListSize() {
            return prev.size();
        }

        @Override
        public int getNewListSize() {
            return next.size();
        }

        @Override
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            EntityCertificate c1 = prev.get(oldItemPosition);
            EntityCertificate c2 = next.get(newItemPosition);
            return c1.id.equals(c2.id);
        }

        @Override
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            EntityCertificate c1 = prev.get(oldItemPosition);
            EntityCertificate c2 = next.get(newItemPosition);
            return c1.equals(c2);
        }
    }

    @Override
    public long getItemId(int position) {
        return items.get(position).id;
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    @Override
    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(inflater.inflate(R.layout.item_certificate, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EntityCertificate certificate = items.get(position);
        holder.powner.recreate(certificate == null ? null : certificate.id);

        holder.unwire();
        holder.bindTo(certificate);
        holder.wire();
    }
}
