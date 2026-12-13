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
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

public class FragmentOptions extends FragmentBase {
    private static final String ARG_SECTION = "settings:section";
    private static final String STATE_QUERY = "settings:query";
    static final String ARG_PAGE = "settings:page";
    static final String ARG_OPTION = "settings:option";
    private static final int HOME = -1;
    private static final int SUPPORT = -2;
    static final long DELAY_SETOPTIONS = 20; // ms

    private static final Pattern FORMAT_ARGUMENT = Pattern.compile("%([0-9]+\\$)?[sd]");
    private static final Pattern DIACRITIC = Pattern.compile("\\p{M}+");
    private static final Pattern WHITESPACE = Pattern.compile("\\s+");

    static final int[] PAGE_TITLES = {
            R.string.title_advanced_section_main,
            R.string.title_advanced_section_synchronize,
            R.string.title_advanced_section_send,
            R.string.title_advanced_section_connection,
            R.string.title_advanced_section_display,
            R.string.title_advanced_section_behavior,
            R.string.title_advanced_section_privacy,
            R.string.title_advanced_section_encryption,
            R.string.title_advanced_section_notifications,
            R.string.title_advanced_caption_integrations,
            R.string.title_advanced_section_misc,
            R.string.title_advanced_section_backup
    };

    static final int[] PAGE_ICONS = {
            R.drawable.twotone_home_24,
            R.drawable.twotone_sync_24,
            R.drawable.twotone_send_24,
            R.drawable.twotone_cloud_24,
            R.drawable.twotone_monitor_24,
            R.drawable.twotone_psychology_24,
            R.drawable.twotone_account_circle_24,
            R.drawable.twotone_lock_24,
            R.drawable.twotone_notifications_24,
            R.drawable.twotone_extension_24,
            R.drawable.twotone_more_24,
            R.drawable.twotone_save_alt_24
    };

    static final List<String> TAB_LABELS = Collections.unmodifiableList(Arrays.asList(
            "main",
            "sync",
            "send",
            "connection",
            "display",
            "behavior",
            "privacy",
            "encryption",
            "notifications",
            "integrations",
            "misc",
            "backup"
    ));

    static String[] OPTIONS_RESTART = new String[]{
            "first", "app_support", "notify_archive",
            "message_swipe", "message_select", "message_junk",
            "folder_actions", "folder_sync",
            "subscriptions",
            "check_authentication", "check_tls", "check_reply_domain", "check_mx", "check_blocklist",
            "send_pending",
            "startup", "answer_single",
            "cards", "beige", "tabular_card_bg", "shadow_unread", "shadow_border", "shadow_highlight", "dividers", "tabular_unread_bg",
            "portrait2", "portrait2c", "portrait_min_size", "landscape", "landscape_min_size",
            "column_width",
            "hide_toolbar", "edge_to_edge", "nav_categories", "nav_last_sync", "nav_count", "nav_unseen_drafts", "nav_count_pinned", "show_unexposed",
            "spacing", "indentation", "date", "date_week", "date_fixed", "date_bold", "date_time", "threading", "threading_unread",
            "show_filtered",
            "highlight_unread", "highlight_color", "account_color", "account_color_size",
            "avatars", "bimi", "gravatars", "libravatars", "favicons", "favicons_partial", "favicons_manifest", "generated_icons", "identicons",
            "circular", "saturation", "brightness", "threshold",
            "authentication", "authentication_indicator",
            "email_format", "prefer_contact", "only_contact", "distinguish_contacts", "show_recipients", "reverse_addresses", "reverse_always",
            "font_size_sender", "sender_ellipsize",
            "subject_top", "subject_italic", "highlight_subject", "font_size_subject", "subject_ellipsize",
            "keywords_header", "labels_header", "flags", "flags_background", "preview", "preview_italic", "preview_lines", "align_header",
            "message_zoom", "overview_mode", "line_spacing", "addresses", "button_extra", "attachments_alt",
            "thumbnails", "pdf_preview", "video_preview", "audio_preview", "barcode_preview",
            "contrast", "hyphenation", "display_font", "monospaced_pre",
            "list_count", "bundled_fonts", "narrow_fonts", "parse_classes",
            "background_color", "text_color", "text_size", "text_font", "text_align", "text_titles", "text_separators",
            "collapse_quotes", "image_placeholders", "inline_images",
            "seekbar", "actionbar", "actionbar_swap", "actionbar_color", "group_category",
            "autoscroll", "swipenav", "updown", "reversed", "swipe_close", "swipe_move", "autoexpand", "autoclose", "onclose",
            "keyboard_margin", "auto_hide_answer", "swipe_reply",
            "move_thread_all", "move_thread_sent",
            "language_detection",
            "quick_filter", "quick_scroll", "quick_actions",
            "experiments", "debug", "log_level", "test1", "test2", "test3", "test4", "test5",
            "webview_legacy", "browser_zoom",
            "show_recent",
            "biometrics",
            "default_light",
            "vt_enabled", "vt_apikey",
            "pdf_preview", "webp",
            "email_junk"
    };

    private int section;
    private boolean hasAccount;
    private String query = "";
    private TextInputEditText input;
    private TextView empty;
    private RecyclerView recycler;
    private SettingsAdapter adapter;
    private List<Row> searchable;

    static FragmentOptions section(int section) {
        FragmentOptions fragment = new FragmentOptions();
        Bundle args = new Bundle();
        args.putInt(ARG_SECTION, section);
        fragment.setArguments(args);
        return fragment;
    }

    static FragmentOptions support() {
        return section(SUPPORT);
    }

    static int pageTitle(int page) {
        return page == 0 ? R.string.redesign_settings_account_setup : PAGE_TITLES[page];
    }

    static FragmentBase page(int page, int option) {
        FragmentBase fragment;
        switch (page) {
            case 0: fragment = new FragmentSetup(); break;
            case 1: fragment = new FragmentOptionsSynchronize(); break;
            case 2: fragment = new FragmentOptionsSend(); break;
            case 3: fragment = new FragmentOptionsConnection(); break;
            case 4: fragment = new FragmentOptionsDisplay(); break;
            case 5: fragment = new FragmentOptionsBehavior(); break;
            case 6: fragment = new FragmentOptionsPrivacy(); break;
            case 7: fragment = new FragmentOptionsEncryption(); break;
            case 8: fragment = new FragmentOptionsNotifications(); break;
            case 9: fragment = new FragmentOptionsIntegrations(); break;
            case 10: fragment = new FragmentOptionsMisc(); break;
            case 11: fragment = new FragmentOptionsBackup(); break;
            default: throw new IllegalArgumentException("Unknown settings page: " + page);
        }
        Bundle args = new Bundle();
        args.putInt(ARG_PAGE, page);
        args.putInt(ARG_OPTION, option);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle state) {
        super.onCreate(state);
        Bundle args = getArguments();
        section = (args == null ? HOME : args.getInt(ARG_SECTION, HOME));
        if (state != null)
            query = state.getString(STATE_QUERY, "");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        outState.putString(STATE_QUERY, query);
        super.onSaveInstanceState(outState);
    }

    @Override
    @NonNull
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle state) {
        return inflater.inflate(R.layout.fragment_options, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle state) {
        super.onViewCreated(view, state);
        int title = (section == HOME ? R.string.title_setup :
                section == SUPPORT ? R.string.redesign_settings_support :
                        RedesignSettingsCatalog.SECTIONS[section].title);
        setTitle("");
        setSubtitle(null);

        TextView heading = view.findViewById(R.id.settings_heading);
        heading.setText(title);
        ViewCompat.setAccessibilityHeading(heading, true);
        ViewCompat.setAccessibilityPaneTitle(view, getString(title));

        recycler = view.findViewById(R.id.settings_rows);
        empty = view.findViewById(R.id.settings_empty);
        ViewCompat.setAccessibilityLiveRegion(empty, ViewCompat.ACCESSIBILITY_LIVE_REGION_POLITE);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        recycler.setItemAnimator(null);
        adapter = new SettingsAdapter();
        recycler.setAdapter(adapter);

        input = view.findViewById(R.id.settings_search_input);
        view.findViewById(R.id.settings_search_container).setVisibility(section == HOME ? View.VISIBLE : View.GONE);
        input.setText(query);
        input.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence value, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence value, int start, int before, int count) {
                query = value.toString();
                render();
                recycler.scrollToPosition(0);
            }

            @Override
            public void afterTextChanged(Editable value) {
            }
        });
        input.setOnEditorActionListener((field, action, event) -> {
            if (action != EditorInfo.IME_ACTION_SEARCH)
                return false;
            Helper.hideKeyboard(field);
            return true;
        });

        if (section == HOME) {
            hasAccount = PreferenceManager.getDefaultSharedPreferences(requireContext())
                    .getBoolean("has_accounts", false);
            DB.getInstance(requireContext()).account().liveSynchronizingAccounts()
                    .observe(getViewLifecycleOwner(), accounts -> {
                        boolean available = (accounts != null && !accounts.isEmpty());
                        if (hasAccount != available) {
                            hasAccount = available;
                            searchable = null;
                            render();
                        }
                    });
        }
        render();
    }

    @Override
    public void onDestroyView() {
        recycler.setAdapter(null);
        searchable = null;
        super.onDestroyView();
    }

    boolean clearSearch() {
        if (section != HOME || input == null || query.isEmpty())
            return false;
        input.setText("");
        input.clearFocus();
        return true;
    }

    private void render() {
        String match = normalize(query);
        List<Row> rows;
        if (section == HOME && !match.isEmpty())
            rows = search(match);
        else if (section == HOME)
            rows = homeRows();
        else if (section == SUPPORT)
            rows = supportRows();
        else
            rows = sectionRows(section);
        adapter.setRows(rows);
        empty.setVisibility(rows.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private List<Row> homeRows() {
        ActivitySetup activity = (ActivitySetup) requireActivity();
        List<Row> rows = new ArrayList<>();
        if (!hasAccount) {
            Row add = row(R.string.redesign_settings_add_account, R.string.redesign_settings_add_account_description,
                    R.drawable.twotone_person_add_24, () -> activity.openSettingsPage(0, R.id.btnQuick));
            add.emphasized = true;
            rows.add(add);
        }
        for (int i = 0; i < RedesignSettingsCatalog.SECTIONS.length; i++) {
            final int index = i;
            RedesignSettingsCatalog.Section group = RedesignSettingsCatalog.SECTIONS[i];
            rows.add(row(group.title, group.subtitle, group.icon, () -> {
                if (group.pages.length == 1 && group.pages[0] != 0)
                    activity.openSettingsPage(group.pages[0], 0);
                else
                    activity.openSettingsSection(index);
            }));
        }
        rows.add(row(R.string.redesign_settings_support, R.string.redesign_settings_support_description,
                R.drawable.twotone_support_24, activity::openSettingsSupport));
        return rows;
    }

    private List<Row> sectionRows(int index) {
        ActivitySetup activity = (ActivitySetup) requireActivity();
        RedesignSettingsCatalog.Section group = RedesignSettingsCatalog.SECTIONS[index];
        List<Row> rows = new ArrayList<>();
        for (int page : group.pages) {
            int title = (page == 0 ? R.string.redesign_settings_add_account : PAGE_TITLES[page]);
            rows.add(row(title, RedesignSettingsCatalog.pageSubtitle(page), PAGE_ICONS[page],
                    () -> activity.openSettingsPage(page, 0)));
        }
        if (group.pages[0] == 0) {
            rows.add(row(R.string.title_setup_accounts, 0, R.drawable.twotone_account_circle_24, activity::openSettingsAccounts));
            rows.add(row(R.string.title_setup_identities, 0, R.drawable.twotone_contacts_24, activity::openSettingsIdentities));
            rows.add(row(R.string.title_setup_reorder_accounts, 0, R.drawable.twotone_reorder_24,
                    () -> activity.onMenuOrder(R.string.title_setup_reorder_accounts, EntityAccount.class.getName())));
            rows.add(row(R.string.title_setup_reorder_folders, 0, R.drawable.twotone_reorder_24,
                    () -> activity.onMenuOrder(R.string.title_setup_reorder_folders, TupleFolderSort.class.getName())));
        }
        return rows;
    }

    private List<Row> supportRows() {
        ActivitySetup activity = (ActivitySetup) requireActivity();
        List<Row> rows = new ArrayList<>();
        rows.add(external(R.string.redesign_settings_help_center, R.drawable.twotone_support_24, activity::onMenuFAQ));
        rows.add(row(R.string.menu_legend, 0, R.drawable.twotone_help_24, activity::onMenuLegend));
        rows.add(row(R.string.redesign_settings_log, 0, R.drawable.twotone_list_alt_24, activity::onMenuLog));
        if (DebugHelper.isAvailable())
            rows.add(row(R.string.title_debug_info, 0, R.drawable.twotone_bug_report_24, activity::onDebugInfo));
        rows.add(external(R.string.menu_issue, R.drawable.twotone_feedback_24, activity::onMenuIssue));
        rows.add(external(R.string.redesign_settings_privacy_policy, R.drawable.twotone_security_24, activity::onMenuPrivacy));
        rows.add(new Row(getString(R.string.menu_about), BuildConfig.VERSION_NAME,
                R.drawable.twotone_info_24, activity::onMenuAbout));
        rows.add(row(R.string.redesign_settings_billing, 0, R.drawable.twotone_extension_24, activity::openSettingsBilling));
        return rows;
    }

    private Row row(int title, int summary, int icon, Runnable action) {
        return new Row(getString(title), summary == 0 ? "" : getString(summary), icon, action);
    }

    private Row external(int title, int icon, Runnable action) {
        Row row = row(title, 0, icon, action);
        row.external = true;
        return row;
    }

    private List<Row> search(String match) {
        if (searchable == null)
            searchable = createSearchIndex();

        String[] parts = match.split(" ");
        List<Row> results = new ArrayList<>();
        for (Row row : searchable) {
            boolean found = true;
            for (String part : parts)
                if (!row.searchText.contains(part)) {
                    found = false;
                    break;
                }
            if (found)
                results.add(row);
        }
        results.sort(Comparator.comparingInt(row -> row.rank(match)));

        Set<String> used = new HashSet<>();
        List<Row> unique = new ArrayList<>();
        for (Row row : results)
            if (used.add(row.identity))
                unique.add(row);
        return unique;
    }

    private List<Row> createSearchIndex() {
        ActivitySetup activity = (ActivitySetup) requireActivity();
        List<Row> rows = homeRows();
        for (int i = 0; i < RedesignSettingsCatalog.SECTIONS.length; i++)
            rows.addAll(sectionRows(i));
        rows.addAll(supportRows());
        for (RedesignSettingsCatalog.Option option : RedesignSettingsCatalog.OPTIONS) {
            int page = option.page;
            String title = WHITESPACE.matcher(FORMAT_ARGUMENT.matcher(getString(option.title))
                    .replaceAll("…").replace("%%", "%")).replaceAll(" ").trim();
            Row row = new Row(title, getString(pageTitle(page)), PAGE_ICONS[page],
                    () -> activity.openSettingsPage(page, option.view));
            row.identity = "option:" + page + ":" + option.view;
            rows.add(row);
        }
        return rows;
    }

    private static String normalize(String text) {
        String decomposed = Normalizer.normalize(text, Normalizer.Form.NFD);
        String plain = DIACRITIC.matcher(decomposed).replaceAll("")
                .toLowerCase(Locale.ROOT).replace("ß", "ss");
        return WHITESPACE.matcher(plain).replaceAll(" ").trim();
    }

    private static class Row {
        final String title;
        final String summary;
        final int icon;
        final Runnable action;
        final String searchTitle;
        final String searchText;
        String identity;
        boolean emphasized;
        boolean external;

        Row(String title, String summary, int icon, Runnable action) {
            this.title = title;
            this.summary = summary;
            this.icon = icon;
            this.action = action;
            this.searchTitle = normalize(title);
            this.searchText = searchTitle + " " + normalize(summary);
            this.identity = searchText;
        }

        int rank(String match) {
            if (searchTitle.equals(match))
                return 0;
            if (searchTitle.startsWith(match))
                return 1;
            return searchTitle.contains(match) ? 2 : 3;
        }
    }

    private class SettingsAdapter extends RecyclerView.Adapter<SettingsHolder> {
        private List<Row> rows = Collections.emptyList();

        void setRows(List<Row> rows) {
            this.rows = rows;
            notifyDataSetChanged();
        }

        @Override
        public int getItemCount() {
            return rows.size();
        }

        @NonNull
        @Override
        public SettingsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new SettingsHolder(LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_redesign_setting, parent, false));
        }

        @Override
        public void onBindViewHolder(@NonNull SettingsHolder holder, int position) {
            Row row = rows.get(position);
            int color = MaterialColors.getColor(holder.card, row.emphasized
                    ? com.google.android.material.R.attr.colorOnSecondaryContainer : com.google.android.material.R.attr.colorOnSurface);
            int detail = MaterialColors.getColor(holder.card, row.emphasized
                    ? com.google.android.material.R.attr.colorOnSecondaryContainer : com.google.android.material.R.attr.colorOnSurfaceVariant);
            holder.card.setCardBackgroundColor(MaterialColors.getColor(holder.card, row.emphasized
                    ? com.google.android.material.R.attr.colorSecondaryContainer : com.google.android.material.R.attr.colorSurfaceContainer));
            holder.title.setTextColor(color);
            holder.title.setText(row.title);
            holder.summary.setTextColor(detail);
            holder.summary.setText(row.summary);
            holder.summary.setVisibility(TextUtils.isEmpty(row.summary) ? View.GONE : View.VISIBLE);
            holder.icon.setImageResource(row.icon);
            ImageViewCompat.setImageTintList(holder.icon, ColorStateList.valueOf(detail));
            holder.trailing.setImageResource(row.external ? R.drawable.twotone_open_in_new_24 : R.drawable.redesign_settings_chevron_24);
            ImageViewCompat.setImageTintList(holder.trailing, ColorStateList.valueOf(detail));
            holder.card.setContentDescription(TextUtils.isEmpty(row.summary) ? row.title : row.title + "\n" + row.summary);
            holder.card.setOnClickListener(v -> {
                if (input.hasFocus()) {
                    Helper.hideKeyboard(input);
                    input.clearFocus();
                }
                row.action.run();
            });
        }
    }

    private static class SettingsHolder extends RecyclerView.ViewHolder {
        final MaterialCardView card;
        final ImageView icon;
        final ImageView trailing;
        final TextView title;
        final TextView summary;

        SettingsHolder(@NonNull View view) {
            super(view);
            card = (MaterialCardView) view;
            icon = view.findViewById(R.id.settings_row_icon);
            trailing = view.findViewById(R.id.settings_row_trailing);
            title = view.findViewById(R.id.settings_row_title);
            summary = view.findViewById(R.id.settings_row_summary);
            ViewCompat.setAccessibilityDelegate(card, new AccessibilityDelegateCompat() {
                @Override
                public void onInitializeAccessibilityNodeInfo(@NonNull View host, @NonNull AccessibilityNodeInfoCompat info) {
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                }
            });
        }
    }

    static void reset(Context context, List<String> options, Runnable confirmed) {
        new MaterialAlertDialogBuilder(context)
                .setIcon(R.drawable.twotone_help_24)
                .setTitle(R.string.title_setup_defaults)
                .setPositiveButton(android.R.string.ok, (dialog, which) -> {
                    SharedPreferences.Editor editor = PreferenceManager.getDefaultSharedPreferences(context).edit();
                    for (String option : options)
                        editor.remove(option);
                    editor.apply();
                    if (confirmed != null)
                        confirmed.run();
                    ToastEx.makeText(context, R.string.title_setup_done, Toast.LENGTH_LONG).show();
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }
}
