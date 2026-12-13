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

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class FragmentCertificates extends FragmentBase {
    private static final String STATE_QUERY = "certificate_search";

    private String query = "";
    private List<EntityCertificate> certificates = Collections.emptyList();
    private boolean loaded;

    @Override
    public void onCreate(@Nullable Bundle state) {
        super.onCreate(state);
        if (state != null)
            query = state.getString(STATE_QUERY, "");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle state) {
        state.putString(STATE_QUERY, query);
        super.onSaveInstanceState(state);
    }

    @Override
    @NonNull
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle state) {
        setTitle(R.string.redesign_certificate_title);
        setSubtitle(null);
        return inflater.inflate(R.layout.fragment_certificates, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle state) {
        super.onViewCreated(view, state);
        ViewCompat.setAccessibilityPaneTitle(view, getString(R.string.redesign_certificate_title));

        RecyclerView list = view.findViewById(R.id.rvCertificate);
        list.setHasFixedSize(true);
        list.setLayoutManager(new LinearLayoutManager(requireContext()));
        AdapterCertificate adapter = new AdapterCertificate(this);
        list.setAdapter(adapter);

        TextView empty = view.findViewById(R.id.certificate_empty);
        ContentLoadingProgressBar wait = view.findViewById(R.id.pbWait);
        View importCertificate = view.findViewById(R.id.certificate_import);
        importCertificate.setOnClickListener(v -> LocalBroadcastManager.getInstance(requireContext())
                .sendBroadcast(new Intent(ActivitySetup.ACTION_IMPORT_CERTIFICATE)));

        loaded = false;
        TextInputEditText search = view.findViewById(R.id.certificate_search_input);
        search.setText(query);
        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence value, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence value, int start, int before, int count) {
                query = value.toString();
                if (loaded)
                    showCertificates(adapter, empty);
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

        DB.getInstance(requireContext()).certificate().liveCertificates().observe(getViewLifecycleOwner(), records -> {
            certificates = (records == null ? Collections.emptyList() : records);
            loaded = true;
            wait.setVisibility(View.GONE);
            showCertificates(adapter, empty);
        });
    }

    @Override
    public void onDestroyView() {
        loaded = false;
        certificates = Collections.emptyList();
        super.onDestroyView();
    }

    private void showCertificates(AdapterCertificate adapter, TextView empty) {
        String term = query.trim().toLowerCase(Locale.ROOT);
        List<EntityCertificate> matches = certificates;
        if (!term.isEmpty()) {
            String fingerprintTerm = term.replace(":", "").replace(" ", "");
            matches = new ArrayList<>();
            for (EntityCertificate certificate : certificates) {
                if (certificate.email.toLowerCase(Locale.ROOT).contains(term) ||
                        (certificate.subject != null && certificate.subject.toLowerCase(Locale.ROOT).contains(term)) ||
                        (!fingerprintTerm.isEmpty() && certificate.fingerprint.toLowerCase(Locale.ROOT)
                                .replace(":", "").contains(fingerprintTerm)))
                    matches.add(certificate);
            }
        }

        adapter.set(matches);
        empty.setText(term.isEmpty() ? R.string.redesign_certificate_empty : R.string.redesign_certificate_no_matches);
        empty.setVisibility(matches.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
