package com.example.assignmenttwo;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Leaderboard screen: fills the five rows from the Leaderboard singleton.
 */
public class LeaderboardActivity extends AppCompatActivity {

    private static final int MAX_ROWS = 5;

    private final int[] rowIds = {
            R.id.row_leaderboard_1,
            R.id.row_leaderboard_2,
            R.id.row_leaderboard_3,
            R.id.row_leaderboard_4,
            R.id.row_leaderboard_5
    };

    private final int[] avatarIds = {
            R.id.iv_leaderboard_avatar1,
            R.id.iv_leaderboard_avatar2,
            R.id.iv_leaderboard_avatar3,
            R.id.iv_leaderboard_avatar4,
            R.id.iv_leaderboard_avatar5
    };

    private final int[] nameIds = {
            R.id.tv_leaderboard_name1,
            R.id.tv_leaderboard_name2,
            R.id.tv_leaderboard_name3,
            R.id.tv_leaderboard_name4,
            R.id.tv_leaderboard_name5
    };

    private final int[] scoreIds = {
            R.id.tv_leaderboard_score1,
            R.id.tv_leaderboard_score2,
            R.id.tv_leaderboard_score3,
            R.id.tv_leaderboard_score4,
            R.id.tv_leaderboard_score5
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
    }

    @Override
    protected void onResume() {
        super.onResume();
        showLeaderboard();
    }

    /**
     * Shows one row per player and hides the unused rows.
     */
    private void showLeaderboard() {
        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();

        for (int i = 0; i < MAX_ROWS; i++) {
            View row = findViewById(rowIds[i]);
            if (i < players.size()) {
                Player player = players.get(i);
                row.setVisibility(View.VISIBLE);
                ((ImageView) findViewById(avatarIds[i])).setImageDrawable(player.getPlayerAvatar());
                ((TextView) findViewById(nameIds[i]))
                        .setText(getString(R.string.scored_by, player.getPlayerName()));
                ((TextView) findViewById(scoreIds[i]))
                        .setText(String.valueOf(player.getPlayerScore()));
            } else {
                row.setVisibility(View.GONE);
            }
        }
    }
}
