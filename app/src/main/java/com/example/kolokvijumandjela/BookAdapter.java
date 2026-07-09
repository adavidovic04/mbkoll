package com.example.kolokvijumandjela;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    private final List<Book> knjige;

    public BookAdapter(List<Book> knjige) {
        this.knjige = knjige;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book knjiga = knjige.get(position);
        holder.tvNaziv.setText(knjiga.getNaziv());
        holder.tvAutor.setText(knjiga.getAutor());
    }

    @Override
    public int getItemCount() {
        return knjige.size();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {
        TextView tvNaziv, tvAutor;

        BookViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNaziv = itemView.findViewById(R.id.tvNaziv);
            tvAutor = itemView.findViewById(R.id.tvAutor);
        }
    }
}