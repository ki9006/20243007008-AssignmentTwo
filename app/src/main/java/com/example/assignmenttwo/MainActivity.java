package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
    }

    // 对应 xml 里 onClick="onClickPlay"
    public void onClickPlay(View view){
        Intent intent = new Intent(this, GameActivity.class);
        startActivity(intent);
    }

    // 对应 xml 里 onClick="onClickLeaderboard"
    public void onClickLeaderboard(View view){
        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
    }
}
