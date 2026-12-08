package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Runs one round: the mole loop, the countdown and the score.
 */
public class GameLogic {

    /** Key used to pass the final score to {@link PlayerActivity}. */
    public static final String EXTRA_FINAL_SCORE = "extra_final_score";

    private static final long MOLE_DISPLAY_TIME = 800L;
    private static final long GAME_DURATION = 30000L;
    private static final int MOLE_GAP_MIN = 300;
    private static final int MOLE_GAP_RANGE = 500;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private final Handler moleHandler;
    private final Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private final Random random;
    private final ArrayList<Mole> moles;
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private boolean isGameRunning;
    private final Context context;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.random = new Random();
        this.moleHandler = new Handler();
        this.currentMoleIndex = -1;

        this.moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            moles.add(new Mole(i, moleViews.get(i)));
        }

        // One mole shows up, waits, hides, then the next one appears.
        this.moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning || isLeavingScreen()) {
                    return;
                }
                if (currentMoleIndex < 0) {
                    showMole(random.nextInt(moles.size()));
                    moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
                } else {
                    hideMole();
                    moleHandler.postDelayed(this, MOLE_GAP_MIN + random.nextInt(MOLE_GAP_RANGE));
                }
            }
        };
    }

    /**
     * Resets the score and starts the mole loop and the timer.
     */
    public void startGame() {
        currentScore = 0;
        currentMoleIndex = -1;
        isGameRunning = true;
        for (Mole mole : moles) {
            mole.setVisible(false);
        }
        updateScoreText();
        updateTimerText((int) (GAME_DURATION / 1000));
        startMoleLoop();
        startTimer();
    }

    /**
     * Counts down from thirty seconds and ends the game at zero.
     */
    public void startTimer() {
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                updateTimerText(timeRemaining);
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                updateTimerText(0);
                endGame();
            }
        };
        gameTimer.start();
    }

    /**
     * Called when the player taps a hole. Only a visible mole scores.
     */
    public void onMoleClicked(int index) {
        if (!isGameRunning || index != currentMoleIndex) {
            return;
        }
        if (!moles.get(index).isVisible()) {
            return;
        }
        currentScore++;
        moles.get(index).setVisible(false);
        currentMoleIndex = -1;
        updateScoreText();
    }

    /**
     * Shows the mole in the given hole.
     */
    public void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void endGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (!(context instanceof Activity)) {
            return;
        }
        Activity activity = (Activity) context;
        if (activity.isFinishing()) {
            return;
        }
        Intent intent = new Intent(context, PlayerActivity.class);
        intent.putExtra(EXTRA_FINAL_SCORE, currentScore);
        activity.startActivity(intent);
        activity.finish();
    }

    private void startMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    private void hideMole() {
        if (currentMoleIndex >= 0) {
            moles.get(currentMoleIndex).setVisible(false);
        }
        currentMoleIndex = -1;
    }

    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }

    private void updateTimerText(int seconds) {
        timerTextView.setText(context.getString(R.string.timer_format, seconds));
    }

    /** True when the activity that owns this game is closing. */
    private boolean isLeavingScreen() {
        return context instanceof Activity && ((Activity) context).isFinishing();
    }
}
