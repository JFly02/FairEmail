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
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceManager;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.shape.ShapeAppearanceModel;

public class ViewCardOptional extends MaterialCardView {
    private boolean cards;
    private boolean compact;
    private int padding;
    private int margin;
    private int ident;
    private Integer color = null;

    public ViewCardOptional(@NonNull Context context) {
        super(context);
        init(context);
    }

    public ViewCardOptional(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public ViewCardOptional(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        cards = prefs.getBoolean("cards", true);
        compact = prefs.getBoolean("compact", false);
        padding = prefs.getInt("view_padding", compact || !cards ? 0 : 1);

        margin = Helper.dp2pixels(context, (padding + (cards ? 1 : 0)) * 2);

        setRadius(cards ? Helper.dp2pixels(context, 16) : 0);
        setCardElevation(0);
        setStrokeWidth(0);
        setCardBackgroundColor(Color.TRANSPARENT);
    }

    public void setGroupCorners(boolean roundTop, boolean roundBottom) {
        float radius = Helper.dp2pixels(getContext(), cards ? 16 : 0);
        ShapeAppearanceModel shape = getShapeAppearanceModel().toBuilder()
                .setTopLeftCornerSize(roundTop ? radius : 0)
                .setTopRightCornerSize(roundTop ? radius : 0)
                .setBottomLeftCornerSize(roundBottom ? radius : 0)
                .setBottomRightCornerSize(roundBottom ? radius : 0)
                .build();
        setShapeAppearanceModel(shape);
    }

    @Override
    protected void onAttachedToWindow() {
        boolean dense = "dense_message".equals(getTag());
        if (dense)
            setPreventCornerOverlap(false);
        if (cards) {
            ViewGroup.MarginLayoutParams lparam = (ViewGroup.MarginLayoutParams) getLayoutParams();
            if (dense)
                lparam.setMargins(Helper.dp2pixels(getContext(), 2), 0,
                        Helper.dp2pixels(getContext(), 2), 0);
            else
                lparam.setMargins(margin, margin, margin, margin);
            setLayoutParams(lparam);
        }

        setContentPadding(dense ? 0 : margin, dense ? 0 : margin,
                dense ? 0 : margin, dense ? 0 : margin);

        super.onAttachedToWindow();
    }

    @Override
    public void setCardBackgroundColor(int color) {
        if (this.color == null || this.color != color) {
            this.color = color;

            SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(getContext());
            boolean cards = prefs.getBoolean("cards", true);
            if (cards && color == Color.TRANSPARENT)
                color = Helper.resolveColor(getContext(), R.attr.colorCardBackground);

            super.setCardBackgroundColor(color);
        }
    }
}
