# Android — Knjige / BookFragment vježba (Java + Groovy Gradle)

> Sve je spremno za copy-paste. Package u kodu je `com.example.knjige` — **zamijeni ga svojim** (onaj koji ti Studio sam napiše na vrhu svakog fajla).

---

## 1. Tekst zadataka

1. Unutar `MainActivity` postaviti **Toolbar** i **ConstraintLayout** sa **svijetlo plavom** pozadinom.
2. Kreirati fragment **BookFragment**.
3. `BookFragment` sadrži **RecyclerView** i služi za prikaz knjiga. U dnu fragmenta dodati dugme sa nazivom **„dodaj"** čija su **slova plave boje**.
4. Dodati **meni** komponentu sa stavkom **book**.

---

## 2. Struktura projekta (šta ćeš imati na kraju)

```
com.example.knjige
├── MainActivity.java
├── BookFragment.java
├── Book.java
└── BookAdapter.java

res/
├── layout/
│   ├── activity_main.xml
│   ├── fragment_book.xml
│   └── item_book.xml
├── menu/
│   └── main_menu.xml
└── values/
    ├── colors.xml
    └── themes.xml   (samo provjera reda parent)
```

---

## 3. Koraci — šta, gdje i zašto

### Korak 0 — Dependencies (build.gradle, Module :app)

**Gdje:** `build.gradle (Module :app)` → blok `dependencies { }`.
**Šta:** dodaj `recyclerview` i `fragment` (ostalo obično već imaš iz template-a).
**Zašto:** zadatak 3 traži RecyclerView, a fragment API dolazi iz `androidx.fragment`.

```groovy
dependencies {
    implementation 'androidx.appcompat:appcompat:1.7.0'
    implementation 'com.google.android.material:material:1.12.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'androidx.recyclerview:recyclerview:1.3.2'
    implementation 'androidx.fragment:fragment:1.8.5'
}
```

Nakon izmjene klikni **Sync Now** (traka gore).

---

### Korak 1 — Boje (res/values/colors.xml)

**Gdje:** `res/values/colors.xml`.
**Šta:** dodaj svijetlo plavu (pozadina) i plavu (slova).
**Zašto:** koristićemo ih u više fajlova, pa ih držimo na jednom mjestu.

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="svijetlo_plava">#BBDEFB</color>
    <color name="plava">#2196F3</color>
    <color name="bijela">#FFFFFFFF</color>
</resources>
```

---

### Korak 2 — Tema mora biti NoActionBar (res/values/themes.xml)

**Gdje:** `res/values/themes.xml`.
**Šta:** provjeri da `parent` završava sa **`.NoActionBar`**.
**Zašto:** ako tema već ima svoj ActionBar, a mi dodamo Toolbar → dobiješ **dvije trake**. Novi Material3 template obično je već NoActionBar; ako nije, promijeni:

```xml
<style name="Base.Theme.Knjige" parent="Theme.Material3.DayNight.NoActionBar">
    <!-- ... -->
</style>
```

---

### Korak 3 — activity_main.xml (Toolbar + ConstraintLayout + container)

**Gdje:** `res/layout/activity_main.xml`.
**Šta:** root je `ConstraintLayout` sa svijetlo plavom pozadinom; gore Toolbar, ispod njega `FrameLayout` u koji ide fragment.
**Zašto:** zadatak 1 (Toolbar + plavi ConstraintLayout), a container nam treba da u njega učitamo `BookFragment`.

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/svijetlo_plava">

    <androidx.appcompat.widget.Toolbar
        android:id="@+id/toolbar"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:background="@color/plava"
        android:minHeight="?attr/actionBarSize"
        app:title="Knjige"
        app:titleTextColor="@color/bijela"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <FrameLayout
        android:id="@+id/fragment_container"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:layout_constraintTop_toBottomOf="@id/toolbar"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

</androidx.constraintlayout.widget.ConstraintLayout>
```

---

### Korak 4 — Meni sa stavkom „book" (res/menu/main_menu.xml)

**Gdje:** desni klik na `res` → **New → Android Resource Directory** → *Resource type:* `menu` (ako foldera nema). Zatim desni klik na `menu` → **New → Menu Resource File** → naziv `main_menu`.
**Šta:** jedna stavka sa naslovom `book`.
**Zašto:** zadatak 4. Meni se kasnije „naduva" u Toolbar preko `onCreateOptionsMenu`.

```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto">

    <item
        android:id="@+id/menu_book"
        android:title="book"
        app:showAsAction="never" />
</menu>
```

---

### Korak 5 — Model Book.java

**Gdje:** desni klik na paket `com.example.knjige` → **New → Java Class** → ime `Book`.
**Šta:** obična klasa sa dva polja.
**Zašto:** RecyclerView prikazuje listu `Book` objekata.

```java
package com.example.knjige;

public class Book {
    private String naziv;
    private String autor;

    public Book(String naziv, String autor) {
        this.naziv = naziv;
        this.autor = autor;
    }

    public String getNaziv() { return naziv; }
    public String getAutor() { return autor; }
}
```

---

### Korak 6 — Izgled jednog reda (res/layout/item_book.xml)

**Gdje:** desni klik na `res/layout` → **New → Layout Resource File** → ime `item_book`.
**Šta:** kako izgleda **jedna** knjiga u listi (naziv + autor).
**Zašto:** RecyclerView za svaki red „naduva" ovaj layout.

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:padding="16dp">

    <TextView
        android:id="@+id/tvNaziv"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="18sp"
        android:textStyle="bold" />

    <TextView
        android:id="@+id/tvAutor"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="14sp" />
</LinearLayout>
```

---

### Korak 7 — BookAdapter.java

**Gdje:** desni klik na paket → **New → Java Class** → ime `BookAdapter`.
**Šta:** spaja listu `Book` sa `item_book.xml` redovima.
**Zašto:** RecyclerView-u treba adapter da zna šta i kako da nacrta.

```java
package com.example.knjige;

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
```

---

### Korak 8 — fragment_book.xml (RecyclerView + dugme „dodaj")

**Gdje:** desni klik na `res/layout` → **New → Layout Resource File** → ime `fragment_book`.
**Šta:** RecyclerView zauzima gornji dio, dugme **„dodaj"** je zakačeno za **dno**; slova su plava (`android:textColor="@color/plava"`).
**Zašto:** zadatak 3.

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <androidx.recyclerview.widget.RecyclerView
        android:id="@+id/recyclerViewKnjige"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintBottom_toTopOf="@id/btnDodaj" />

    <Button
        android:id="@+id/btnDodaj"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_margin="16dp"
        android:text="dodaj"
        android:textColor="@color/plava"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

</androidx.constraintlayout.widget.ConstraintLayout>
```

> **Napomena:** default Material dugme ima obojenu pozadinu, pa se plava slova slabije vide. Ako želiš da plava slova jasno „iskoče" (ravno dugme bez pozadine), dodaj u `<Button>`:
> `style="@style/Widget.Material3.Button.TextButton"`

---

### Korak 9 — BookFragment.java

**Gdje:** desni klik na paket → **New → Java Class** → ime `BookFragment`.
**Šta:** naduva `fragment_book`, postavi RecyclerView (`LinearLayoutManager` + `BookAdapter`) i zakači klik na dugme.
**Zašto:** zadatak 2 + 3.

```java
package com.example.knjige;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BookFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        // Naduvaj XML fragment_book u View
        return inflater.inflate(R.layout.fragment_book, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Testni podaci
        List<Book> knjige = new ArrayList<>();
        knjige.add(new Book("Na Drini ćuprija", "Ivo Andrić"));
        knjige.add(new Book("Prokleta avlija", "Ivo Andrić"));
        knjige.add(new Book("Derviš i smrt", "Meša Selimović"));

        // RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewKnjige);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(new BookAdapter(knjige));

        // Dugme "dodaj"
        Button btnDodaj = view.findViewById(R.id.btnDodaj);
        btnDodaj.setOnClickListener(v ->
                Toast.makeText(requireContext(), "Dodaj knjigu", Toast.LENGTH_SHORT).show()
                // ovdje ide tvoja logika za dodavanje nove knjige
        );
    }
}
```

---

### Korak 10 — MainActivity.java

**Gdje:** `MainActivity.java`.
**Šta:** postavi Toolbar kao app bar, učitaj `BookFragment` u container, naduvaj meni.
**Zašto:** povezuje zadatke 1, 2 i 4.

```java
package com.example.knjige;

import android.os.Bundle;
import android.view.Menu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1) Toolbar kao glavni app bar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // 2) Učitaj BookFragment u container (samo prvi put, da se ne dupla pri rotaciji)
        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new BookFragment())
                    .commit();
        }
    }

    // 4) Meni sa stavkom "book"
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }
}
```

---

### Korak 11 — Pokretanje

1. **Build → Make Project** (ili `Ctrl+F9`) — ne smije biti crvenog.
2. Pokreni na emulatoru/telefonu.
3. Provjera:
   - Gore je **plavi Toolbar** sa naslovom „Knjige", pozadina ekrana **svijetlo plava**.
   - U sredini **lista knjiga** (RecyclerView).
   - Dolje dugme **„dodaj"** sa **plavim slovima**.
   - U desnom uglu Toolbar-a tri tačkice (⋮) → stavka **„book"**.

---

## Mapiranje zadatak → gdje je riješen

| Zadatak | Fajl(ovi) |
|---|---|
| 1. Toolbar + ConstraintLayout (svijetlo plava) | `activity_main.xml`, `MainActivity.java`, `colors.xml`, `themes.xml` |
| 2. BookFragment | `BookFragment.java`, `fragment_book.xml`, `MainActivity.java` (učitavanje) |
| 3. RecyclerView + dugme „dodaj" (plava slova) | `fragment_book.xml`, `item_book.xml`, `Book.java`, `BookAdapter.java`, `BookFragment.java` |
| 4. Meni sa stavkom „book" | `res/menu/main_menu.xml`, `MainActivity.java` (`onCreateOptionsMenu`) |
