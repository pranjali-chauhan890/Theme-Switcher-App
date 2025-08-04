package com.v2v.themeswitcher;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
Switch themeSwitch;
private static final String PREFS = "theme_prefs";
private static final String DARK_MODE = "dark_mode";
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        boolean dark = prefs.getBoolean(DARK_MODE, false);
        setTheme(dark?R.style.AppTheme_Dark: R.style.AppTheme);


        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        themeSwitch = findViewById(R.id.theme);
        themeSwitch.setChecked(dark);

        themeSwitch.setOnCheckedChangeListener((v, state)->{
            Toast.makeText(this, state?"Checked":"Unchecked", Toast.LENGTH_SHORT).show();
            prefs.edit().putBoolean(DARK_MODE, state).apply();
            recreate();
        });
    }
}