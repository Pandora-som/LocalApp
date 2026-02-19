package com.example.localapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView messageView;
    Button btnRu, btnIt, btnKor;
    Context context;
    Resources resources;
    @Override
    protected void attachBaseContext(Context newBase) {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(newBase);
        String lang = prefs.getString("Locale.Helper.Selected.Language", "en");
        super.attachBaseContext(LocaleHelper.setLocale(newBase, lang));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnRu = findViewById(R.id.btn_ru);
        btnIt = findViewById(R.id.btn_it);
        btnKor = findViewById(R.id.btn_kor);

        Fragment homeFragment = new HomeFragment();
        if(savedInstanceState == null) {
            setCurrentFragment(homeFragment);
        }

        btnRu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeLanguage("ru");
                recreate();
            }
        });

        btnIt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeLanguage("it");
                recreate();
            }
        });
        btnKor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeLanguage("ko");
                recreate();
            }
        });
    }
    private void setCurrentFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .setReorderingAllowed(true)
                .add(R.id.flFragment, fragment, null)
                .commit();
    }
    private void changeLanguage(String lang) {
        LocaleHelper.setLocale(this, lang);
        recreate();
    }
}