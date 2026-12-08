package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Player screen: shows the final score and lets the player enter a name and avatar.
 */
public class PlayerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
    }

    /**
     * Called by the "Submit" button.
     */
    public void onclickSubmit(View view) {
        finish();
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
