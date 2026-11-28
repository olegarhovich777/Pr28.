package com.example.pr28;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // === Солнце ===
        ImageView sunImageView = findViewById(R.id.sun);

        // Анимация восхода
        Animation sunRiseAnimation = AnimationUtils.loadAnimation(this, R.anim.sun_rise);
        // Анимация захода (Задание 2)
        Animation sunSetAnimation = AnimationUtils.loadAnimation(this, R.anim.sunset);

        // Запускаем восход, после его окончания — заход
        sunRiseAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) { }

            @Override
            public void onAnimationEnd(Animation animation) {
                // Через небольшую паузу запускаем закат
                sunImageView.postDelayed(() -> {
                    // Сбрасываем трансформации, чтобы закат начался с корректной позиции
                    sunImageView.setAnimation(null);
                    sunImageView.startAnimation(sunSetAnimation);
                }, 500);
            }

            @Override
            public void onAnimationRepeat(Animation animation) { }
        });

        sunImageView.startAnimation(sunRiseAnimation);

        // === Минутная стрелка ===
        ImageView clockImageView = findViewById(R.id.clock);
        Animation clockTurnAnimation = AnimationUtils.loadAnimation(this, R.anim.clock_turn);
        clockImageView.startAnimation(clockTurnAnimation);

        // === Часовая стрелка ===
        ImageView hourImageView = findViewById(R.id.hour_hand);
        Animation hourTurnAnimation = AnimationUtils.loadAnimation(this, R.anim.hour_turn);
        hourImageView.startAnimation(hourTurnAnimation);
    }
}