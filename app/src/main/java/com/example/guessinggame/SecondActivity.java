package com.example.guessinggame;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView tvWord;
    private String targetWord = "علی";
    // بقیه مثل قبل...

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        if (isWordComplete()) {
            Toast.makeText(this, "تبریک! هر دو کلمه رو درست حدس زدی!\nمحمد و علی (علیهما السلام)", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private boolean isWordComplete() {
        return false;
    }
}