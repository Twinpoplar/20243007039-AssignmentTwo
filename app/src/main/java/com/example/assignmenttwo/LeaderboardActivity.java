package com.example.assignmenttwo;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Leaderboard screen: lists the best five scores.
 */
public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
    }
}
