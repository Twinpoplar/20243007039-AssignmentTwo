package com.example.assignmenttwo;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Game screen: 3x3 grid of mole holes with a 30 second timer.
 */
public class GameActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
    }
}
