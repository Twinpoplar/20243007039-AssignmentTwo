package com.example.assignmenttwo;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Player screen: shows the score and saves a name plus avatar choice.
 */
public class PlayerActivity extends AppCompatActivity {

    private TextView tvPlayerscore;
    private EditText etPlayername;
    private RadioGroup rgAvatar;
    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tvPlayerscore = (TextView) findViewById(R.id.tv_playerscore);
        etPlayername = (EditText) findViewById(R.id.et_playername);
        rgAvatar = (RadioGroup) findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra(GameLogic.EXTRA_FINAL_SCORE, 0);
        tvPlayerscore.setText(getString(R.string.score_format, finalScore));
    }

    /**
     * Called by the "Submit" button.
     */
    public void onclickSubmit(View view) {
        String playerName = etPlayername.getText().toString().trim();
        if (playerName.isEmpty()) {
            Toast.makeText(this, R.string.enter_name, Toast.LENGTH_SHORT).show();
            return;
        }

        Player player = new Player(playerName, getSelectedAvatar(), finalScore);
        Leaderboard.getInstance().updateLeaderboard(player);

        finish();
        startActivity(new Intent(this, LeaderboardActivity.class));
    }

    /**
     * Maps the selected radio button to its mole avatar.
     */
    private Drawable getSelectedAvatar() {
        int checkedId = rgAvatar.getCheckedRadioButtonId();
        if (checkedId == R.id.rb_blue) {
            return getDrawable(R.drawable.img_blue_mole);
        } else if (checkedId == R.id.rb_orange) {
            return getDrawable(R.drawable.img_orange_mole);
        } else if (checkedId == R.id.rb_green) {
            return getDrawable(R.drawable.img_green_mole);
        } else if (checkedId == R.id.rb_purple) {
            return getDrawable(R.drawable.img_purple_mole);
        } else if (checkedId == R.id.rb_pink) {
            return getDrawable(R.drawable.img_pink_mole);
        }
        return getDrawable(R.drawable.img_grey_mole);
    }
}
