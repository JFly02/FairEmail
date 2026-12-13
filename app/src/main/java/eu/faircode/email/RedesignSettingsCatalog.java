/* SPDX-License-Identifier: GPL-3.0-or-later */

package eu.faircode.email;

import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.StringRes;

final class RedesignSettingsCatalog {
    // These page numbers are also used by existing settings intents and fragment results.
    static final Section[] SECTIONS = {
            new Section(R.string.redesign_settings_accounts, R.string.redesign_settings_accounts_summary,
                    R.drawable.twotone_account_circle_24, 0),
            new Section(R.string.redesign_settings_inbox, R.string.redesign_settings_inbox_summary,
                    R.drawable.twotone_monitor_24, 4, 5),
            new Section(R.string.redesign_settings_delivery, R.string.redesign_settings_delivery_summary,
                    R.drawable.twotone_sync_24, 1, 2, 3),
            new Section(R.string.redesign_settings_alerts, R.string.redesign_settings_alerts_summary,
                    R.drawable.twotone_notifications_24, 8),
            new Section(R.string.redesign_settings_security, R.string.redesign_settings_security_summary,
                    R.drawable.twotone_lock_24, 6, 7),
            new Section(R.string.redesign_settings_data, R.string.redesign_settings_data_summary,
                    R.drawable.twotone_save_alt_24, 11),
            new Section(R.string.redesign_settings_tools, R.string.redesign_settings_tools_summary,
                    R.drawable.twotone_extension_24, 9, 10)
    };

    static final Option[] OPTIONS = RedesignSettingsIndex.buildOptions();

    private static final int[] PAGE_SUBTITLES = {
            R.string.redesign_settings_page_setup,
            R.string.redesign_settings_page_sync,
            R.string.redesign_settings_page_send,
            R.string.redesign_settings_page_connection,
            R.string.redesign_settings_page_display,
            R.string.redesign_settings_page_behavior,
            R.string.redesign_settings_page_privacy,
            R.string.redesign_settings_page_encryption,
            R.string.redesign_settings_page_alerts,
            R.string.redesign_settings_page_integrations,
            R.string.redesign_settings_page_misc,
            R.string.redesign_settings_page_backup
    };

    private RedesignSettingsCatalog() {
    }

    @StringRes
    static int pageSubtitle(int page) {
        return page >= 0 && page < PAGE_SUBTITLES.length ? PAGE_SUBTITLES[page] : 0;
    }

    static final class Section {
        @StringRes final int title;
        @StringRes final int subtitle;
        @DrawableRes final int icon;
        final int[] pages;

        Section(@StringRes int title, @StringRes int subtitle, @DrawableRes int icon, int... pages) {
            this.title = title;
            this.subtitle = subtitle;
            this.icon = icon;
            this.pages = pages;
        }
    }

    static final class Option {
        final int page;
        @IdRes final int view;
        @StringRes final int title;

        Option(int page, @IdRes int view, @StringRes int title) {
            this.page = page;
            this.view = view;
            this.title = title;
        }
    }
}
