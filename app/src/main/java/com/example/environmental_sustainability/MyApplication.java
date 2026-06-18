package com.example.environmental_sustainability;

import android.app.Application;
import android.media.MediaPlayer;

import com.example.environmental_sustainability.R;

public class MyApplication extends Application {

    private static MediaPlayer mediaPlayer;

    @Override
    public void onCreate() {
        super.onCreate();

        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(this, R.raw.music); // تأكد من وجود music في res/raw/
            mediaPlayer.setLooping(true); // تشغيل الصوت بشكل متكرر
            mediaPlayer.setVolume(0.5f, 0.5f); // خفض مستوى الصوت إلى 50%
            mediaPlayer.start();
        }
    }

    public static MediaPlayer getMediaPlayer() {
        return mediaPlayer;
    }

    @Override
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        if (level == TRIM_MEMORY_UI_HIDDEN) {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        }
    }
}
