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
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;

import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;

public class DrawerSectionButton extends AppCompatTextView {
    private final CharSequence title;
    private final Drawable icon;
    private final Drawable disclosure;

    public DrawerSectionButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        title = getText();
        Drawable[] drawables = getCompoundDrawablesRelative();
        icon = drawables[0];
        disclosure = drawables[2];
    }

    void setNavigationExpanded(boolean expanded) {
        setText(expanded ? title : null);
        setContentDescription(expanded ? null : title);
        setCompoundDrawablesRelative(icon, null, expanded ? disclosure : null, null);
    }

    void setDisclosureLevel(int level) {
        if (disclosure != null)
            disclosure.setLevel(level);
        ViewCompat.setStateDescription(this, getResources().getText(level == 1
                ? R.string.title_accessibility_collapsed
                : R.string.title_accessibility_expanded));
    }

    @Override
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }
}
