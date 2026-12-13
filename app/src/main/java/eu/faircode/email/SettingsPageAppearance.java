package eu.faircode.email;

/*
    This file is part of FairEmail.

    FairEmail is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.
*/

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;

import com.google.android.material.color.MaterialColors;

final class SettingsPageAppearance {
    private SettingsPageAppearance() {
    }

    static void apply(FragmentBase fragment, View root, Bundle args, boolean firstDisplay) {
        int page = args.getInt(FragmentOptions.ARG_PAGE);
        int option = firstDisplay ? args.getInt(FragmentOptions.ARG_OPTION) : 0;
        int title = FragmentOptions.pageTitle(page);
        fragment.setTitle(title);
        fragment.setSubtitle(null);
        ViewCompat.setAccessibilityPaneTitle(root, root.getResources().getString(title));

        int surface = MaterialColors.getColor(root, com.google.android.material.R.attr.colorSurfaceContainer);
        style(root, surface, Helper.dp2pixels(root.getContext(), 48), Helper.dp2pixels(root.getContext(), 24));

        int space = Helper.dp2pixels(root.getContext(), 12);
        root.setPaddingRelative(Math.max(space, root.getPaddingStart()), root.getPaddingTop(),
                Math.max(space, root.getPaddingEnd()), root.getPaddingBottom());

        if (option != 0) {
            if (fragment instanceof FragmentSetup)
                ((FragmentSetup) fragment).prepareSearch(option);
            root.post(() -> showOption(fragment, root, option));
        }
    }

    private static void style(View view, int surface, int minTouch, int radius) {
        if (view instanceof CardView) {
            CardView card = (CardView) view;
            card.setCardBackgroundColor(surface);
            card.setRadius(radius);
        }
        if (view instanceof SwitchCompat || view instanceof Button || view instanceof ImageButton)
            view.setMinimumHeight(Math.max(minTouch, view.getMinimumHeight()));
        if (view instanceof ImageButton) {
            ViewGroup.LayoutParams params = view.getLayoutParams();
            if (params.width > 0 && params.width < minTouch)
                params.width = minTouch;
            if (params.height > 0 && params.height < minTouch)
                params.height = minTouch;
            view.setMinimumWidth(Math.max(minTouch, view.getMinimumWidth()));
            view.setLayoutParams(params);
            ((ImageButton) view).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            if (TextUtils.isEmpty(view.getContentDescription())) {
                int description = actionDescription(view.getId());
                if (description != 0)
                    view.setContentDescription(view.getResources().getText(description));
            }
        }

        if (view instanceof TextView && view.getId() != View.NO_ID &&
                view.getResources().getResourceEntryName(view.getId()).startsWith("tvCaption")) {
            TextView title = (TextView) view;
            TextViewCompat.setTextAppearance(title, com.google.android.material.R.style.TextAppearance_Material3_TitleLarge);
            title.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
            title.setTextAlignment(View.TEXT_ALIGNMENT_VIEW_START);
            ViewCompat.setAccessibilityHeading(title, true);
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++)
                style(group.getChildAt(i), surface, minTouch, radius);
        }
    }

    private static int actionDescription(int id) {
        if (id == R.id.ibHelp)
            return R.string.redesign_settings_help_center;
        if (id == R.id.ibWelcome)
            return R.string.title_welcome;
        if (id == R.id.ibExtra)
            return R.string.redesign_settings_more_setup;
        if (id == R.id.ibSync)
            return R.string.redesign_settings_sync_backup;
        if (id == R.id.ibOpenKeychain)
            return R.string.redesign_settings_open_provider;
        if (id == R.id.ibChannelUpdated)
            return R.string.redesign_settings_update_notifications;
        if (id == R.id.ibSqliteCache)
            return R.string.redesign_settings_restart;
        return 0;
    }

    private static void showOption(FragmentBase fragment, View root, int option) {
        if (!root.isAttachedToWindow())
            return;
        View field = root.findViewById(option);
        if (field == null || !field.isShown()) {
            ToastEx.makeText(root.getContext(), R.string.redesign_settings_search_unavailable, Toast.LENGTH_SHORT).show();
            return;
        }

        fragment.scrollTo(option, -16);
        field.post(() -> {
            int width = field.getWidth();
            int height = field.getHeight();
            if (width == 0 || height == 0 || !field.isAttachedToWindow())
                return;
            GradientDrawable highlight = new GradientDrawable();
            highlight.setColor(Color.TRANSPARENT);
            highlight.setStroke(Helper.dp2pixels(field.getContext(), 2),
                    MaterialColors.getColor(field, com.google.android.material.R.attr.colorOnSecondaryContainer));
            highlight.setCornerRadius(Helper.dp2pixels(field.getContext(), 8));
            highlight.setBounds(0, 0, width, height);
            field.getOverlay().add(highlight);
            field.postDelayed(() -> field.getOverlay().remove(highlight), 2400);
        });
    }
}
