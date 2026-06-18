package com.example.environmental_sustainability;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.environmental_sustainability.R;

public class Scoree extends AppCompatActivity {

    private TextView scoreTextView;
    private MediaPlayer cheersSound;
    private MediaPlayer failSound;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_scoree);

        scoreTextView = findViewById(R.id.score_text_view);

        int score = getIntent().getIntExtra("score", 0);

        scoreTextView.setText("Result: " + score);

        cheersSound = MediaPlayer.create(this, R.raw.cheers);
        failSound = MediaPlayer.create(this, R.raw.fail);

        if (score > 6) {
            cheersSound.start();
        } else if (score <= 5) {
            failSound.start();
        }

        Button goToMainButton = findViewById(R.id.go_to_main_button);
        goToMainButton.setOnClickListener(v -> {
            Intent intent = new Intent(Scoree.this, MainPage.class);
            startActivity(intent);
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (cheersSound != null) {
            cheersSound.release();
            cheersSound = null;
        }
        if (failSound != null) {
            failSound.release();
            failSound = null;
        }
    }
}
