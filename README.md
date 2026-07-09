Korak 1 — build.gradle (Module :app) (Groovy)

Otvori Gradle Scripts → build.gradle (Module :app). U dependencies { ... } bloku provjeri da imaš ovo (dodaj što fali):

groovydependencies {
    implementation 'androidx.appcompat:appcompat:1.7.0'
    implementation 'com.google.android.material:material:1.12.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'androidx.fragment:fragment:1.8.5'
}


Klikni Sync Now gore desno.

Korak 2 — Tema mora biti NoActionBar


Ovo je razlog #1 za crash („already has an action bar"). Otvori res/values/themes.xml i provjeri da parent teme završava na .NoActionBar:
xml<style name="Base.Theme.Knjige" parent="Theme.Material3.DayNight.NoActionBar">
Ako ne završava na .NoActionBar, samo dodaj taj sufiks. (Ima i themes.xml (night) — isto provjeri.)


Korak 3 — Boja u colors.xml
res/values/colors.xml, dodaj unutar <resources>:
xml<color name="svijetlo_plava">#BBDEFB</color>


Korak 4 — activity_main.xml
Obriši sve i zalijepi:


xml<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/svijetlo_plava">

    <androidx.appcompat.widget.Toolbar
        android:id="@+id/toolbar"
        android:layout_width="0dp"
        android:layout_height="?attr/actionBarSize"
        android:background="@color/svijetlo_plava"
        app:title="Knjige"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <androidx.fragment.app.FragmentContainerView
        android:id="@+id/container"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:layout_constraintTop_toBottomOf="@id/toolbar"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintBottom_toBottomOf="parent" />

</androidx.constraintlayout.widget.ConstraintLayout>
id="@+id/main" namjerno ostaje — da ti edge-to-edge kod koji je Studio sam generisao u MainActivity i dalje kompajlira. FragmentContainerView je prazan kontejner; u njega ćemo ubaciti fragment u sljedećem koraku (prikazivanje), ovo je samo priprema.
Korak 5 — MainActivity.java
Ne diraj postojeće linije (EdgeToEdge, insets listener ako ih imaš). Dodaj samo dvije linije za toolbar:
javapackage com.example.knjige;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
    }
}


Korak 6 — Kreiranje BookFragment
Radimo ručno (čisto, bez newInstance boilerplate-a koji ti Fragment wizard nabaca).
6a — layout: desni klik na res/layout → New → Layout Resource File. Ime: fragment_book. Root element ostavi/upiši androidx.constraintlayout.widget.ConstraintLayout. Zalijepi:


xml<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/svijetlo_plava">

    <TextView
        android:id="@+id/tvNaslov"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Book fragment"
        android:textSize="20sp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

</androidx.constraintlayout.widget.ConstraintLayout>

6b — klasa: desni klik na package (gdje je MainActivity) → New → Java Class → ime BookFragment. Obriši sadržaj i zalijepi:
javapackage com.example.knjige;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class BookFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_book, container, false);
    }
}

Uradi Build → Make Project — ne bi smjelo biti crvenog. Javi kad ovo prođe pa idemo na Korak 7 (prikazivanje BookFragment u container-u).
