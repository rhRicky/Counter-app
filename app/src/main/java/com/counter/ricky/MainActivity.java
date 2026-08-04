package com.counter.ricky;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS = "counter";
    private static final String KEY_COUNT = "count";
    private static final float DISABLED_ALPHA = 0.35f;

    private TextView tvCount;
    private ImageButton btnMinus;

    private int count;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCount = findViewById(R.id.tvCount);
        btnMinus = findViewById(R.id.btnMinus);

        if (savedInstanceState != null) {
            count = savedInstanceState.getInt(KEY_COUNT, 0);
        } else {
            count = getSharedPreferences(PREFS, MODE_PRIVATE).getInt(KEY_COUNT, 0);
        }
        updateDisplay(false);

        btnMinus.setOnClickListener(v -> change(-1));
        findViewById(R.id.btnPlus).setOnClickListener(v -> change(1));
        findViewById(R.id.btnReset).setOnClickListener(v -> {
            count = 0;
            updateDisplay(true);
        });
    }

    private void change(int delta) {
        count = Math.max(0, count + delta);
        updateDisplay(true);
    }

    private void updateDisplay(boolean animate) {
        tvCount.setText(String.valueOf(count));
        boolean canDecrement = count > 0;
        btnMinus.setEnabled(canDecrement);
        btnMinus.setAlpha(canDecrement ? 1f : DISABLED_ALPHA);
        if (animate) {
            tvCount.animate()
                    .scaleX(0.9f).scaleY(0.9f)
                    .setDuration(60)
                    .withEndAction(() -> tvCount.animate()
                            .scaleX(1f).scaleY(1f)
                            .setDuration(160)
                            .start())
                    .start();
        }
        getSharedPreferences(PREFS, MODE_PRIVATE)
                .edit().putInt(KEY_COUNT, count).apply();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_COUNT, count);
    }
}
