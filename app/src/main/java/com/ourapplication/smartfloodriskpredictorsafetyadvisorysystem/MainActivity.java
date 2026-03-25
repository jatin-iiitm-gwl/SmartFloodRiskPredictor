package com.ourapplication.smartfloodriskpredictorsafetyadvisorysystem;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    MediaPlayer thunder, rainSound;
    Handler handler = new Handler();
    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🌧 RAIN ANIMATION
        startRain(R.id.rain1, 0);
        startRain(R.id.rain2, 200);
        startRain(R.id.rain3, 400);
        startRain(R.id.rain4, 600);

        // ☁ CLOUDS
        animateCloudLeft(R.id.cloud1, 12000);
        animateCloudRight(R.id.cloud2, 15000);
        animateCloudLeft(R.id.cloud3, 10000);
        animateCloudRight(R.id.cloud4, 14000);
        animateCloudLeft(R.id.cloud5, 16000);
        animateCloudRight(R.id.cloud6, 13000);
        animateCloudLeft(R.id.cloud7, 17000);

        // 🌊 WAVES
        animateWave(R.id.wave1, 4000, -1000f);
        animateWave(R.id.wave2, 4500, 1000f);
        animateWave(R.id.wave3, 5000, -1000f);
        animateWave(R.id.wave4, 5500, 1000f);

        // 🎧 RAIN SOUND
        rainSound = MediaPlayer.create(this, R.raw.rain_sound);
        if (rainSound != null) {
            rainSound.setLooping(true);
            rainSound.setVolume(0.4f, 0.4f);
            rainSound.start();
        }

        // ⚡ LIGHTNING + THUNDER
        FrameLayout container = findViewById(R.id.lightningContainer);
        View flash = findViewById(R.id.flashView);

        thunder = MediaPlayer.create(this, R.raw.thunder);

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                flash.setAlpha(1f);
                flash.animate().alpha(0f).setDuration(150).start();

                LightningView lightning = new LightningView(MainActivity.this);
                container.addView(lightning);

                handler.postDelayed(() -> container.removeView(lightning), 500);

                if (thunder != null) thunder.start();

                handler.postDelayed(this, 2200);
            }
        }, 1500);
    }

    private void startRain(int id, float startY) {
        View rain = findViewById(id);
        ObjectAnimator anim = ObjectAnimator.ofFloat(rain, "translationY", startY, startY + 900f);
        anim.setDuration(1300 + random.nextInt(400));
        anim.setRepeatCount(ValueAnimator.INFINITE);
        anim.start();
    }

    private void animateCloudLeft(int id, int duration) {
        ImageView cloud = findViewById(id);
        ObjectAnimator anim = ObjectAnimator.ofFloat(cloud, "translationX", -400f, 800f);
        anim.setDuration(duration);
        anim.setRepeatCount(ValueAnimator.INFINITE);
        anim.start();
    }

    private void animateCloudRight(int id, int duration) {
        ImageView cloud = findViewById(id);
        ObjectAnimator anim = ObjectAnimator.ofFloat(cloud, "translationX", 800f, -400f);
        anim.setDuration(duration);
        anim.setRepeatCount(ValueAnimator.INFINITE);
        anim.start();
    }

    private void animateWave(int id, int duration, float direction) {
        ImageView wave = findViewById(id);
        ObjectAnimator anim = ObjectAnimator.ofFloat(wave, "translationX", 0f, direction);
        anim.setDuration(duration);
        anim.setRepeatCount(ValueAnimator.INFINITE);
        anim.setInterpolator(new LinearInterpolator());
        anim.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (rainSound != null) {
            rainSound.release();
            rainSound = null;
        }

        if (thunder != null) {
            thunder.release();
            thunder = null;
        }
    }
}