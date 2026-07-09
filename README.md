# Android — Knjige / BookFragment vježba (Java + Groovy Gradle)

> Sve je spremno za copy-paste. Package u kodu je `com.example.knjige` — **zamijeni ga svojim** (onaj koji ti Studio sam napiše na vrhu svakog fajla).

---

## 1. Tekst zadataka

1. Unutar `MainActivity` postaviti **Toolbar** i **ConstraintLayout** sa **svijetlo plavom** pozadinom.
2. Kreirati fragment **BookFragment**.
3. `BookFragment` sadrži **RecyclerView** i služi za prikaz knjiga. U dnu fragmenta dodati dugme sa nazivom **„dodaj"** čija su **slova plave boje**.
4. Dodati **meni** komponentu sa stavkom **book**.
5. Klikom na book unutar main activity se prikazujr book fragment
6. 6.Klikom na dugmr otvara se forma za dodavanje nove knjigr 

7.forma ima naziv knjigr, broj strana(edittext brojcanog tipa),check box ispred kog stoji labela procitano, dugmr za potvrdu i dugme za odustajanjr. Klikom na dugme za odustajanjr zatvori formu.
Klikom na potvrfu dodati knjigu u recleyview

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

---

## 4. Nastavak — zadaci 5, 6 i 7

> **Šta se mijenja u odnosu na prvih 11 koraka:** `MainActivity.java` dobija **jednu novu metodu** (postojeće metode se ne diraju), a `BookFragment.java` iz **Koraka 9** se **zamjenjuje proširenom verzijom** — jer sam zadatak 6 traži da dugme „dodaj" sada otvara formu umjesto da javlja Toast. **Book, BookAdapter i item_book.xml ostaju netaknuti.** Svi ostali koraci (1–8, 10, 11) ostaju isti.

### Tekst zadataka (nastavak)

5. Klikom na stavku **book** u meniju (unutar MainActivity) prikazuje se **BookFragment**.
6. Klikom na dugme **„dodaj"** otvara se **forma** za dodavanje nove knjige.
7. Forma ima: **naziv knjige**, **broj strana** (EditText brojčanog tipa), **CheckBox** ispred kog stoji labela **„pročitano"**, **dugme za potvrdu** i **dugme za odustajanje**. Klikom na dugme za odustajanje zatvara se forma; klikom na potvrdu dodaje se knjiga u RecyclerView.

---

### Korak 12 — Zadatak 5: meni „book" prikazuje BookFragment

**Gdje:** `MainActivity.java` — dodaj **novu** metodu `onOptionsItemSelected` (postojeće `onCreate` i `onCreateOptionsMenu` ne diraš).
**Šta:** hvatamo klik na stavku „book" i učitavamo `BookFragment` u container.
**Zašto:** zadatak 5.

```java
// Dodaj ove importe na vrh MainActivity (ako ih već nema):
import android.view.MenuItem;
import androidx.annotation.NonNull;

// Dodaj OVU metodu u MainActivity (npr. odmah ispod onCreateOptionsMenu):
@Override
public boolean onOptionsItemSelected(@NonNull MenuItem item) {
    if (item.getItemId() == R.id.menu_book) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new BookFragment())
                .commit();
        return true;
    }
    return super.onOptionsItemSelected(item);
}
```

---

### Korak 13 — Zadatak 7: layout forme (res/layout/dialog_add_book.xml)

**Gdje:** desni klik na `res/layout` → **New → Layout Resource File** → ime `dialog_add_book`.
**Šta:** polja forme — naziv, broj strana (brojčani `inputType="number"`), i red sa labelom „pročitano" ispred CheckBox-a.
**Zašto:** ovaj layout „naduvamo" u AlertDialog. Dugmad **Potvrdi/Odustani** dajemo kao dugmad samog dijaloga (Korak 14), pa ih ovdje nema.

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:padding="20dp">

    <EditText
        android:id="@+id/etNaziv"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Naziv knjige"
        android:inputType="text" />

    <EditText
        android:id="@+id/etBrojStrana"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Broj strana"
        android:inputType="number" />

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        android:gravity="center_vertical"
        android:layout_marginTop="8dp">

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="pročitano"
            android:layout_marginEnd="8dp" />

        <CheckBox
            android:id="@+id/cbProcitano"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content" />
    </LinearLayout>
</LinearLayout>
```

> **Bitno za zadatak 7:** `android:inputType="number"` je ono što EditText čini **brojčanog tipa** (tastatura sa brojevima). Labela „pročitano" je TextView **ispred** CheckBox-a u istom horizontalnom redu.

---

### Korak 14 — Zadaci 6 + 7: proširena BookFragment.java

**Gdje:** `BookFragment.java` — **zamijeni cijeli fajl** ovom verzijom.
**Šta se promijenilo u odnosu na Korak 9:**
- lista `knjige` i `adapter` su sada **polja klase** (da im forma može pristupiti pri dodavanju),
- dugme „dodaj" više ne javlja Toast, nego poziva metodu `prikaziFormu()`,
- `prikaziFormu()` pravi AlertDialog sa `dialog_add_book`, čita polja, i na **Potvrdi** dodaje knjigu u listu + `notifyItemInserted`; na **Odustani** zatvara formu.

```java
package com.example.knjige;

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
```

**Objašnjenje ključnih dijelova:**
- `setView(forma)` ubacuje naš `dialog_add_book` layout u dijalog.
- `setPositiveButton("Potvrdi", ...)` = **dugme za potvrdu** → čita polja i dodaje knjigu.
- `setNegativeButton("Odustani", ...)` = **dugme za odustajanje** → `dialog.dismiss()` zatvara formu.
- `notifyItemInserted(...)` javlja RecyclerView-u da je stigao novi red pa se lista osvježi.

> **Napomena o modelu:** pošto `Book` iz Koraka 5 ima `naziv` i drugi tekstualni red, broj strana i status „pročitano" prikazujemo u tom drugom redu (`detalji`). Tako model, adapter i `item_book.xml` **ostaju nepromijenjeni**. (U „pravoj" aplikaciji bi se u `Book` dodala polja `brojStrana` i `procitano`, ali za ovaj kolokvijum ovo je dovoljno i čuva prvih 11 koraka netaknutim.)

---

### Korak 15 — Provjera (nastavak)

1. Tri tačkice (⋮) u Toolbaru → **book** → prikaže se BookFragment sa listom knjiga.  →  **Zadatak 5**
2. Dugme **„dodaj"** → otvara se forma: naziv, broj strana (brojčani), checkbox „pročitano", dugme Potvrdi i dugme Odustani.  →  **Zadatak 6**
3. **Odustani** zatvori formu bez promjene. **Potvrdi** doda novu knjigu na dno liste.  →  **Zadatak 7**

---

## Mapiranje zadatak → gdje je riješen (nastavak)

| Zadatak | Fajl(ovi) |
|---|---|
| 5. Meni „book" prikazuje BookFragment | `MainActivity.java` (`onOptionsItemSelected`) |
| 6. Dugme „dodaj" otvara formu | `BookFragment.java` (`prikaziFormu()`) |
| 7. Forma (naziv, broj strana, „pročitano", Potvrdi/Odustani) → dodaje u RecyclerView | `dialog_add_book.xml`, `BookFragment.java` |
