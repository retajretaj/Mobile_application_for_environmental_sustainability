package com.example.environmental_sustainability;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.media.MediaPlayer;
import android.view.accessibility.AccessibilityManager;

import com.example.environmental_sustainability.R;

public class MainPage extends AppCompatActivity {

    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_page);

        // تحقق من تمكين إمكانية الوصول
        AccessibilityManager accessibilityManager = (AccessibilityManager) getSystemService(ACCESSIBILITY_SERVICE);

        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            Toast.makeText(this, "This entire page is not accessible.", Toast.LENGTH_LONG).show();
        }

        // زر "Done" للانتقال إلى صفحة الفيديو
        Button doneButton = findViewById(R.id.doneButton);
        doneButton.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_YES);
        doneButton.setContentDescription("الانتقال إلى الفيديو");

        doneButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainPage.this, Video.class);
            startActivity(intent);
        });

        // تشغيل الصوت الخلفي
        mediaPlayer = MyApplication.getMediaPlayer();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mediaPlayer != null) {
            try {
                if (!mediaPlayer.isPlaying()) {
                    mediaPlayer.start();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        View welcomeText = findViewById(R.id.welcome_text);
        if (welcomeText != null) {
            welcomeText.sendAccessibilityEvent(android.view.accessibility.AccessibilityEvent.TYPE_VIEW_FOCUSED);
        }
    }
}
