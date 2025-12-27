package com.example.guessinggame;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private TextView tvWord;
    private String targetWord = "محمد";
    private char[] displayedWord;
    private Set<Character> guessed = new HashSet<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvWord = findViewById(R.id.tvWord);
        initializeWordDisplay();

        // اتصال همه دکمه‌ها
        setupButton(R.id.btn_alef, 'ا');
        setupButton(R.id.btn_be, 'ب');
        setupButton(R.id.btn_pe, 'پ');
        setupButton(R.id.btn_te, 'ت');
        setupButton(R.id.btn_se, 'ث');
        setupButton(R.id.btn_jim, 'ج');
        setupButton(R.id.btn_che, 'چ');
        setupButton(R.id.btn_he, 'ح');
        setupButton(R.id.btn_khe, 'خ');
        setupButton(R.id.btn_dal, 'د');
        setupButton(R.id.btn_zal, 'ذ');
        setupButton(R.id.btn_re, 'ر');
        setupButton(R.id.btn_ze, 'ز');
        setupButton(R.id.btn_zhe, 'ژ');
        setupButton(R.id.btn_sin, 'س');
        setupButton(R.id.btn_shin, 'ش');
        setupButton(R.id.btn_sad, 'ص');
        setupButton(R.id.btn_zad, 'ض');
        setupButton(R.id.btn_ta, 'ط');
        setupButton(R.id.btn_za, 'ظ');
        setupButton(R.id.btn_ayn, 'ع');
        setupButton(R.id.btn_gheyn, 'غ');
        setupButton(R.id.btn_fe, 'ف');
        setupButton(R.id.btn_qaf, 'ق');
        setupButton(R.id.btn_kaf, 'ک');
        setupButton(R.id.btn_gaf, 'گ');
        setupButton(R.id.btn_lam, 'ل');
        setupButton(R.id.btn_mim, 'م');
        setupButton(R.id.btn_noon, 'ن');
        setupButton(R.id.btn_vav, 'و');
        setupButton(R.id.btn_hee, 'ه');
        setupButton(R.id.btn_ye, 'ی');
    }

    private void setupButton(int buttonId, char letter) {
        Button btn = findViewById(buttonId);
        btn.setOnClickListener(v -> handleGuess(letter));
    }

    private void initializeWordDisplay() {
        displayedWord = new char[targetWord.length() * 2 - 1];
        for (int i = 0; i < targetWord.length(); i++) {
            displayedWord[i * 2] = '_';
            if (i < targetWord.length() - 1) displayedWord[i * 2 + 1] = ' ';
        }
        updateDisplay();
    }

    private void handleGuess(char letter) {
        if (guessed.contains(letter)) {
            Toast.makeText(this, "این حرف رو قبلاً زدی!", Toast.LENGTH_SHORT).show();
            return;
        }
        guessed.add(letter);

        boolean found = false;
        for (int i = 0; i < targetWord.length(); i++) {
            if (targetWord.charAt(i) == letter) {
                displayedWord[i * 2] = letter;
                found = true;
            }
        }

        updateDisplay();

        if (found) {
            Toast.makeText(this, "درست بود!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "اشتباه بود!", Toast.LENGTH_SHORT).show();
        }

        if (isWordComplete()) {
            Toast.makeText(this, "آفرین! کلمه درست بود: محمد\nحالا مرحله بعدی...", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, SecondActivity.class));
            finish();
        }
    }

    private void updateDisplay() {
        tvWord.setText(new String(displayedWord));
    }

    private boolean isWordComplete() {
        for (int i = 0; i < targetWord.length(); i++) {
            if (displayedWord[i * 2] == '_') return false;
        }
        return true;
    }
}