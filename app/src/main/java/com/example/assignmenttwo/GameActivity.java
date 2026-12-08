package com.example.assignmenttwo;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Game screen: builds the nine holes and hands the game to GameLogic.
 */
public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        ArrayList<ImageView> moleViews = new ArrayList<>();
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_01));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_02));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_03));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_04));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_05));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_06));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_07));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_08));
        moleViews.add((ImageView) findViewById(R.id.iv_without_mole_09));

        TextView scoreText = (TextView) findViewById(R.id.tv_score_text);
        TextView timerText = (TextView) findViewById(R.id.tv_timer_text);

        gameLogic = new GameLogic(this, moleViews, scoreText, timerText);

        for (int index = 0; index < moleViews.size(); index++) {
            final int moleIndex = index;
            moleViews.get(index).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    gameLogic.onMoleClicked(moleIndex);
                }
            });
        }

        gameLogic.startGame();
    }
}
