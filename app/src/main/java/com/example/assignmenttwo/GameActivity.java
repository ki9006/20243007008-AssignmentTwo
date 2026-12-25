package com.example.assignmenttwo;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class GameActivity extends AppCompatActivity {
    private TextView tvScore;
    private int score = 0;
    private final Random random = new Random();
    private final Handler handler = new Handler();
    private Button[] moles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        tvScore = findViewById(R.id.tv_score);
        moles = new Button[]{
                findViewById(R.id.mole1), findViewById(R.id.mole2), findViewById(R.id.mole3),
                findViewById(R.id.mole4), findViewById(R.id.mole5), findViewById(R.id.mole6),
                findViewById(R.id.mole7), findViewById(R.id.mole8), findViewById(R.id.mole9)
        };

        for (Button btn : moles) {
            btn.setOnClickListener(v -> {
                Button clicked = (Button) v;
                if (!clicked.getText().toString().isEmpty()) {
                    score++;
                    tvScore.setText("Score: " + score);
                    clicked.setText("");
                }
            });
        }

        startMoleTimer();
    }

    private void startMoleTimer() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                // 先清空全部
                for (Button b : moles) b.setText("");
                // 随机一个出现地鼠
                int idx = random.nextInt(moles.length);
                moles[idx].setText("🐹");
                handler.postDelayed(this, 800);
            }
        }, 500);
    }
}
