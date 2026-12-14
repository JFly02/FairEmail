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

import static android.view.View.IMPORTANT_FOR_ACCESSIBILITY_NO;
import static android.view.View.IMPORTANT_FOR_ACCESSIBILITY_YES;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public class AdapterNavAccountFolder extends RecyclerView.Adapter<AdapterNavAccountFolder.ViewHolder> {
    private static final String COLLAPSED_ACCOUNT_PREFIX = "nav_collapsed_account.";
    private Context context;
    private LifecycleOwner owner;
    private LayoutInflater inflater;
    private final SharedPreferences prefs;

    private boolean nav_last_sync;
    private boolean nav_count;
    private boolean nav_count_pinned;
    private boolean nav_unseen_drafts;
    private boolean nav_categories;
    private boolean show_unexposed;

    private int dp6;
    private int dp12;
    private int colorUnread;
    private int textColorSecondary;
    private int colorWarning;

    private boolean expanded = true;
    private boolean folders = true;
    private List<TupleAccountFolder> all = new ArrayList<>();
    private List<Row> items = new ArrayList<>();

    private NumberFormat NF = NumberFormat.getNumberInstance();
    private DateFormat TF;
    private DateFormat DF;

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {
        private View view;
        private ImageView ivItem;
        private ImageView ivBadge;
        private TextView tvCount;
        private TextView tvItem;
        private TextView tvItemExtra;
        private ImageView ivExtra;
        private ImageView ivWarning;
        private ImageButton ibExpander;

        ViewHolder(View itemView) {
            super(itemView);

            view = itemView.findViewById(R.id.clItem);
            ivItem = itemView.findViewById(R.id.ivItem);
            ivBadge = itemView.findViewById(R.id.ivBadge);
            tvCount = itemView.findViewById(R.id.tvCount);
            tvItem = itemView.findViewById(R.id.tvItem);
            tvItemExtra = itemView.findViewById(R.id.tvItemExtra);
            ivExtra = itemView.findViewById(R.id.ivExtra);
            ivWarning = itemView.findViewById(R.id.ivWarning);
            ibExpander = itemView.findViewById(R.id.ibNavFolderExpander);
        }

        private void wire() {
            view.setOnClickListener(this);
            view.setOnLongClickListener(this);
            ivWarning.setOnClickListener(this);
            ibExpander.setOnClickListener(this);
        }

        private void unwire() {
            view.setOnClickListener(null);
            view.setOnLongClickListener(null);
            ivWarning.setOnClickListener(null);
            ibExpander.setOnClickListener(null);
        }

        private void bindTo(Row row) {
            TupleAccountFolder account = row.account;
            int start = (account.folderId == null ? 0 : (expanded ? dp12 * Math.min(row.depth, 4) : dp6));
            view.setPaddingRelative(start, 0, 0, 0);

            String name = account.getName(context);
            ibExpander.setVisibility(expanded && row.hasChildren ? View.VISIBLE : View.GONE);
            if (expanded && row.hasChildren) {
                int label = (account.folderId == null
                        ? (row.collapsed ? R.string.redesign_folders_expand_shortcuts : R.string.redesign_folders_collapse_shortcuts)
                        : (row.collapsed ? R.string.redesign_folders_expand_children : R.string.redesign_folders_collapse_children));
                String action = context.getString(label, name);
                ibExpander.setImageLevel(row.collapsed ? 1 /* more */ : 0 /* less */);
                ibExpander.setContentDescription(action);
                ViewCompat.setTooltipText(ibExpander, action);
            }

            if (account.folderName == null) {
                if ("connected".equals(account.state))
                    ivItem.setImageResource(account.primary
                            ? R.drawable.twotone_folder_special_24
                            : R.drawable.twotone_folder_done_24);
                else
                    ivItem.setImageResource(account.backoff_until == null
                            ? R.drawable.twotone_folder_24
                            : R.drawable.twotone_update_24);
            } else {
                if ("syncing".equals(account.folderSyncState))
                    ivItem.setImageResource(R.drawable.twotone_compare_arrows_24);
                else if ("downloading".equals(account.folderSyncState))
                    ivItem.setImageResource(R.drawable.twotone_cloud_download_24);
                else if (account.executing > 0)
                    ivItem.setImageResource(R.drawable.twotone_dns_24);
                else
                    ivItem.setImageResource("connected".equals(account.folderState)
                            ? R.drawable.twotone_folder_done_24
                            : R.drawable.twotone_folder_24);
            }

            int count;
            if ((!nav_unseen_drafts && EntityFolder.DRAFTS.equals(account.folderType)))
                count = account.messages;
            else
                count = account.unseen;

            ivBadge.setVisibility(count == 0 || expanded ? View.GONE : View.VISIBLE);

            tvCount.setText(Helper.formatNumber(count, 99, NF));
            tvCount.setVisibility(count == 0 || expanded || !nav_count_pinned ? View.GONE : View.VISIBLE);

            Integer color = (account.folderName == null ? account.color : account.folderColor);
            if (color == null || !ActivityBilling.isPro(context))
                ivItem.clearColorFilter();
            else
                ivItem.setColorFilter(color);

            int unexposed = (show_unexposed ? account.unexposed : 0);
            if (count == 0 && unexposed == 0)
                tvItem.setText(name);
            else {
                StringBuilder sb = new StringBuilder();
                if (count > 0)
                    sb.append(NF.format(count));
                if (unexposed > 0)
                    sb.append('\u2B51');
                tvItem.setText(context.getString(R.string.title_name_count, name, sb));
            }

            tvItem.setTextColor(count == 0 ? textColorSecondary : colorUnread);
            tvItem.setTypeface(count == 0 ? Typeface.DEFAULT : Typeface.DEFAULT_BOLD);
            tvItem.setVisibility(expanded ? View.VISIBLE : View.GONE);

            ivItem.setContentDescription(tvItem.getText());
            ivItem.setImportantForAccessibility(expanded ? IMPORTANT_FOR_ACCESSIBILITY_NO : IMPORTANT_FOR_ACCESSIBILITY_YES);

            if (account.folderName == null) {
                if (account.last_connected != null && expanded && nav_last_sync) {
                    Calendar cal = Calendar.getInstance();
                    cal.set(Calendar.HOUR_OF_DAY, 0);
                    cal.set(Calendar.MINUTE, 0);
                    cal.set(Calendar.SECOND, 0);
                    cal.set(Calendar.MILLISECOND, 0);
                    if (account.last_connected < cal.getTimeInMillis())
                        tvItemExtra.setText(DF.format(account.last_connected));
                    else
                        tvItemExtra.setText(TF.format(account.last_connected));
                    tvItemExtra.setVisibility(View.VISIBLE);
                } else
                    tvItemExtra.setVisibility(View.GONE);
            } else {
                tvItemExtra.setText(NF.format(account.messages));
                tvItemExtra.setVisibility(nav_count && expanded ? View.VISIBLE : View.GONE);
            }

            ivExtra.setVisibility(View.GONE);

            Integer percent = account.getQuotaPercentage();

            if (account.error != null && account.folderName == null) {
                ivWarning.setImageResource(R.drawable.twotone_warning_24);
                ivWarning.setVisibility(expanded ? View.VISIBLE : View.GONE);
                view.setBackgroundColor(expanded ? Color.TRANSPARENT : colorWarning);
            } else if (percent != null && percent > EntityAccount.QUOTA_WARNING && account.folderName == null) {
                ivWarning.setImageResource(R.drawable.twotone_disc_full_24);
                ivWarning.setVisibility(expanded ? View.VISIBLE : View.GONE);
                view.setBackgroundColor(expanded ? Color.TRANSPARENT : colorWarning);
            } else {
                ivWarning.setVisibility(View.GONE);
                view.setBackgroundColor(Color.TRANSPARENT);
            }
        }

        @Override
        public void onClick(View v) {
            int pos = getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION)
                return;

            Row row = items.get(pos);
            if (v == ibExpander) {
                toggle(row);
                return;
            }

            TupleAccountFolder account = row.account;
            LocalBroadcastManager lbm = LocalBroadcastManager.getInstance(context);

            if (account.folderName != null)
                lbm.sendBroadcast(
                        new Intent(ActivityView.ACTION_VIEW_MESSAGES)
                                .putExtra("account", account.id)
                                .putExtra("folder", account.folderId)
                                .putExtra("type", account.folderType));
            else {
                if (v.getId() == R.id.ivWarning && account.error == null) {
                    ToastEx.makeText(context, R.string.title_legend_quota, Toast.LENGTH_LONG).show();
                    return;
                }

                lbm.sendBroadcast(
                        new Intent(ActivityView.ACTION_VIEW_FOLDERS)
                                .putExtra("id", account.id));
            }
        }

        @Override
        public boolean onLongClick(View v) {
            int pos = getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION)
                return false;

            TupleAccountFolder account = items.get(pos).account;
            if (account.folderName != null)
                return false;

            Bundle args = new Bundle();
            args.putLong("id", account.id);

            new SimpleTask<EntityFolder>() {
                @Override
                protected EntityFolder onExecute(Context context, Bundle args) {
                    long id = args.getLong("id");

                    DB db = DB.getInstance(context);
                    return db.folder().getFolderByType(id, EntityFolder.INBOX);
                }

                @Override
                protected void onExecuted(Bundle args, EntityFolder inbox) {
                    if (inbox == null)
                        return;

                    LocalBroadcastManager lbm = LocalBroadcastManager.getInstance(context);
                    lbm.sendBroadcast(
                            new Intent(ActivityView.ACTION_VIEW_MESSAGES)
                                    .putExtra("account", inbox.account)
                                    .putExtra("folder", inbox.id)
                                    .putExtra("type", inbox.type));
                }

                @Override
                protected void onException(Bundle args, Throwable ex) {
                    // Ignored
                }
            }.execute(context, owner, args, "account:inbox");

            return true;
        }
    }

    AdapterNavAccountFolder(Context context, LifecycleOwner owner) {
        this.context = context;
        this.owner = owner;
        this.inflater = LayoutInflater.from(context);

        this.prefs = PreferenceManager.getDefaultSharedPreferences(context);
        this.nav_last_sync = prefs.getBoolean("nav_last_sync", true);
        this.nav_count = prefs.getBoolean("nav_count", false);
        this.nav_count_pinned = prefs.getBoolean("nav_count_pinned", false);
        this.nav_unseen_drafts = prefs.getBoolean("nav_unseen_drafts", false);
        this.nav_categories = prefs.getBoolean("nav_categories", false);
        this.show_unexposed = prefs.getBoolean("show_unexposed", false);

        boolean highlight_unread = prefs.getBoolean("highlight_unread", true);
        int colorHighlight = prefs.getInt("highlight_color", Helper.resolveColor(context, R.attr.colorUnreadHighlight));

        this.dp6 = Helper.dp2pixels(context, 6);
        this.dp12 = Helper.dp2pixels(context, 12);
        this.colorUnread = (highlight_unread ? colorHighlight : Helper.resolveColor(context, R.attr.colorUnread));
        this.textColorSecondary = Helper.resolveColor(context, android.R.attr.textColorSecondary);
        this.colorWarning = ColorUtils.setAlphaComponent(Helper.resolveColor(context, R.attr.colorWarning), 128);

        this.TF = Helper.getTimeInstance(context, SimpleDateFormat.SHORT);
        this.DF = new SimpleDateFormat(
                android.text.format.DateFormat.getBestDateTimePattern(Locale.getDefault(), "dd-MM"),
                Locale.getDefault());

        setHasStableIds(false);
    }

    public void set(@NonNull List<TupleAccountFolder> accounts, boolean expanded, boolean folders) {
        Log.i("Set nav accounts=" + accounts.size());

        if (all != accounts) {
            all = new ArrayList<>(accounts);
            TupleAccountFolder.sort(all, nav_categories, context);
        }

        List<Row> visible = new ArrayList<>();
        Map<Long, List<TupleAccountFolder>> accountFolders = new HashMap<>();
        if (folders)
            for (TupleAccountFolder item : all)
                if (item.folderId != null)
                    accountFolders.computeIfAbsent(item.id, unused -> new ArrayList<>()).add(item);

        for (TupleAccountFolder item : all)
            if (item.folderId == null) {
                List<TupleAccountFolder> shortcuts = accountFolders.get(item.id);
                boolean collapsed = prefs.getBoolean(COLLAPSED_ACCOUNT_PREFIX + item.uuid, false);
                visible.add(new Row(item, 0, shortcuts != null, collapsed));
                if (shortcuts != null && !collapsed)
                    appendShortcuts(visible, shortcuts);
            }

        DiffUtil.DiffResult diff = DiffUtil.calculateDiff(new DiffCallback(items, visible), false);

        this.expanded = expanded;
        this.folders = folders;
        this.items = visible;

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

    public void setExpanded(boolean expanded) {
        if (this.expanded != expanded) {
            this.expanded = expanded;
            notifyItemRangeChanged(0, getItemCount());
        }
    }

    public void setFolders(boolean folders) {
        if (this.folders != folders)
            set(all, expanded, folders);
    }

    public boolean hasFolders() {
        for (TupleAccountFolder item : all)
            if (item.folderName != null)
                return true;
        return false;
    }

    private static void appendShortcuts(List<Row> visible, List<TupleAccountFolder> shortcuts) {
        Map<Long, TupleAccountFolder> foldersById = new HashMap<>();
        Map<String, TupleAccountFolder> foldersByName = new HashMap<>();
        for (TupleAccountFolder folder : shortcuts) {
            foldersById.put(folder.folderId, folder);
            foldersByName.put(folder.folderName, folder);
        }

        Map<Long, List<TupleAccountFolder>> children = new HashMap<>();
        for (TupleAccountFolder folder : shortcuts) {
            TupleAccountFolder parent = foldersById.get(folder.folderParent);
            // A shortcut can be pinned on its own or imported before the first sync.
            if (parent == null) {
                String parentName = EntityFolder.getParentName(folder.folderName, folder.folderSeparator);
                while (parentName != null && parent == null) {
                    parent = foldersByName.get(parentName);
                    parentName = EntityFolder.getParentName(parentName, folder.folderSeparator);
                }
            }
            Long parentId = (parent == null || parent == folder ? null : parent.folderId);
            children.computeIfAbsent(parentId, unused -> new ArrayList<>()).add(folder);
        }

        appendChildren(visible, children, null, 1);
    }

    private static void appendChildren(List<Row> visible, Map<Long, List<TupleAccountFolder>> children,
                                       Long parentId, int depth) {
        List<TupleAccountFolder> folders = children.get(parentId);
        if (folders == null)
            return;

        for (TupleAccountFolder folder : folders) {
            boolean hasChildren = children.containsKey(folder.folderId);
            visible.add(new Row(folder, depth, hasChildren, folder.folderCollapsed));
            if (hasChildren && !folder.folderCollapsed)
                appendChildren(visible, children, folder.folderId, depth + 1);
        }
    }

    private void toggle(Row row) {
        if (!row.hasChildren)
            return;

        TupleAccountFolder item = row.account;
        if (item.folderId == null) {
            prefs.edit().putBoolean(COLLAPSED_ACCOUNT_PREFIX + item.uuid, !row.collapsed).apply();
            set(all, expanded, folders);
            return;
        }

        Bundle args = new Bundle();
        args.putLong("id", item.folderId);
        args.putBoolean("collapsed", !row.collapsed);

        new SimpleTask<Void>() {
            @Override
            protected Void onExecute(Context context, Bundle args) {
                DB.getInstance(context).folder().setFolderCollapsed(args.getLong("id"), args.getBoolean("collapsed"));
                return null;
            }

            @Override
            protected void onException(Bundle args, Throwable ex) {
                Log.e(ex);
                ToastEx.makeText(context, new ThrowableWrapper(ex).getSafeMessage(), Toast.LENGTH_LONG).show();
            }
        }.execute(context, owner, args, "folder:collapse");
    }

    private static class Row {
        final TupleAccountFolder account;
        final int depth;
        final boolean hasChildren;
        final boolean collapsed;

        Row(TupleAccountFolder account, int depth, boolean hasChildren, boolean collapsed) {
            this.account = account;
            this.depth = depth;
            this.hasChildren = hasChildren;
            this.collapsed = collapsed;
        }
    }

    private static class DiffCallback extends DiffUtil.Callback {
        private final List<Row> prev;
        private final List<Row> next;

        DiffCallback(List<Row> prev, List<Row> next) {
            this.prev = prev;
            this.next = next;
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
            TupleAccountFolder a1 = prev.get(oldItemPosition).account;
            TupleAccountFolder a2 = next.get(newItemPosition).account;
            return a1.id.equals(a2.id) &&
                    Objects.equals(a1.folderId, a2.folderId);
        }

        @Override
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            Row oldRow = prev.get(oldItemPosition);
            Row newRow = next.get(newItemPosition);
            TupleAccountFolder a1 = oldRow.account;
            TupleAccountFolder a2 = newRow.account;
            return oldRow.depth == newRow.depth &&
                    oldRow.hasChildren == newRow.hasChildren &&
                    oldRow.collapsed == newRow.collapsed &&
                    Objects.equals(a1.order, a2.order) &&
                    // Account
                    a1.primary == a2.primary &&
                    Objects.equals(a1.name, a2.name) &&
                    Objects.equals(a1.color, a2.color) &&
                    Objects.equals(a1.state, a2.state) &&
                    Objects.equals(a1.last_connected, a2.last_connected) &&
                    Objects.equals(a1.error, a2.error) &&
                    // Folder
                    a1.equals(a2);
        }
    }

    @Override
    public long getItemId(int position) {
        return items.get(position).account.id;
    }

    TupleAccountFolder getItemAtPosition(int pos) {
        if (pos >= 0 && pos < items.size())
            return items.get(pos).account;
        else
            return null;
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    @Override
    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(inflater.inflate(R.layout.item_nav, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.unwire();
        holder.bindTo(items.get(position));
        holder.wire();
    }
}
