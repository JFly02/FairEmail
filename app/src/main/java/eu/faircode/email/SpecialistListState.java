package eu.faircode.email;

/*
    This file is part of FairEmail.

    FairEmail is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published
    by the Free Software Foundation, either version 3 of the License,
    or (at your option) any later version.
*/

import android.view.View;
import android.widget.TextView;

import androidx.annotation.StringRes;

final class SpecialistListState {
    private SpecialistListState() {
    }

    static void show(View root, boolean empty, boolean searching,
                     @StringRes int title, @StringRes int hint) {
        View state = root.findViewById(R.id.specialist_empty);
        state.setVisibility(empty ? View.VISIBLE : View.GONE);
        if (!empty)
            return;

        TextView heading = state.findViewById(R.id.specialist_empty_title);
        TextView description = state.findViewById(R.id.specialist_empty_hint);
        heading.setText(searching ? R.string.specialist_list_no_results : title);
        description.setText(searching ? R.string.specialist_list_no_results_hint : hint);
    }
}
