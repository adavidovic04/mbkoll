package com.example.kolokvijumandjela;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BookFragment extends Fragment {

    // Sada su polja klase (Korak 9 ih je imao kao lokalne promjenljive)
    private final List<Book> knjige = new ArrayList<>();
    private BookAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_book, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Testni podaci
        knjige.add(new Book("Na Drini ćuprija", "Ivo Andrić"));
        knjige.add(new Book("Prokleta avlija", "Ivo Andrić"));
        knjige.add(new Book("Derviš i smrt", "Meša Selimović"));

        // RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewKnjige);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new BookAdapter(knjige);
        recyclerView.setAdapter(adapter);

        // Dugme "dodaj" -> otvori formu (zadatak 6)
        Button btnDodaj = view.findViewById(R.id.btnDodaj);
        btnDodaj.setOnClickListener(v -> prikaziFormu());
    }

    // Zadatak 7 — forma za dodavanje nove knjige
    private void prikaziFormu() {
        // Naduvaj layout forme
        View forma = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_add_book, null);

        EditText etNaziv = forma.findViewById(R.id.etNaziv);
        EditText etBrojStrana = forma.findViewById(R.id.etBrojStrana);
        CheckBox cbProcitano = forma.findViewById(R.id.cbProcitano);

        new AlertDialog.Builder(requireContext())
                .setTitle("Nova knjiga")
                .setView(forma)
                // Dugme za POTVRDU
                .setPositiveButton("Potvrdi", (dialog, which) -> {
                    String naziv = etNaziv.getText().toString().trim();
                    String strana = etBrojStrana.getText().toString().trim();
                    boolean procitano = cbProcitano.isChecked();

                    if (naziv.isEmpty()) {
                        Toast.makeText(requireContext(),
                                "Unesi naziv knjige", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Drugi red u listi prikazuje broj strana i da li je pročitano
                    String detalji = "Strana: " + (strana.isEmpty() ? "-" : strana)
                            + " · Pročitano: " + (procitano ? "Da" : "Ne");

                    // Dodaj knjigu u RecyclerView
                    knjige.add(new Book(naziv, detalji));
                    adapter.notifyItemInserted(knjige.size() - 1);
                })
                // Dugme za ODUSTAJANJE — zatvara formu
                .setNegativeButton("Odustani", (dialog, which) -> dialog.dismiss())
                .show();
    }
}