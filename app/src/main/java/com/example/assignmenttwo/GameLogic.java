package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * All of the Whack-A-Mole rules: the 30 second round, the repeating mole
 * appearance and the score.
 *
 * <p>The brief asks for two particular Android mechanisms:</p>
 * <ul>
 *     <li>a {@link Handler} schedules the mole loop, so the UI thread is never
 *     blocked (Appendix E, item 1);</li>
 *     <li>a {@link CountDownTimer} drives the round and updates the timer
 *     once per second (Appendix E, item 2).</li>
 * </ul>
 */
public class GameLogic {

    /** How long one mole stays up, in milliseconds. */
    private static final long MOLE_DISPLAY_TIME = 1000L;

    /** Total length of a round, in milliseconds. */
    private static final long GAME_DURATION = 30000L;

    /** Interval between countdown updates, in milliseconds. */
    private static final long TIMER_TICK = 1000L;

    private int currentScore;
    private int timeRemaining;
    /** Index of the mole that is up, or -1 when every hole is empty. */
    private int currentMoleIndex = -1;

    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;

    private ArrayList<Mole> moles;
    private TextView scoreTextView;
    private TextView timerTextView;

    private boolean isGameRunning;
    private Context context;

    /**
     * Prepares the nine moles and their click handling. The round does not
     * begin until {@link #startGame()} is called.
     *
     * @param context    host activity, also used to open the player screen
     * @param moleViews  the nine hole views in board order
     * @param scoreText  text view displaying the current score
     * @param timerText  text view displaying the seconds remaining
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;

        this.moleHandler = new Handler(Looper.getMainLooper());
        this.random = new Random();
        this.moles = new ArrayList<>();

        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            this.moles.add(mole);

            final int boardIndex = i;
            mole.getImageView().setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    onMoleTapped(boardIndex);
                }
            });
        }

        this.moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }

                // Remember the old hole, hide it, then bring up a different one.
                int previousIndex = currentMoleIndex;
                hideMole();
                showMole(randomFreeIndex(previousIndex));
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
    }

    /**
     * Resets the score, starts the countdown and starts the mole loop.
     */
    public void startGame() {
        stopGame();

        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / TIMER_TICK);
        updateScoreText();
        timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));

        startTimer();
        startMoleLoop();
    }

    /**
     * Starts, or restarts, the 30 second countdown.
     */
    public void startTimer() {
        if (gameTimer != null) {
            gameTimer.cancel();
        }

        gameTimer = new CountDownTimer(GAME_DURATION, TIMER_TICK) {
            @Override
            public void onTick(long millisUntilFinished) {
                // CountDownTimer ticks immediately, so ceiling keeps the first
                // tick at 30 and the display aligned with the 30 second round.
                timeRemaining = (int) Math.ceil(millisUntilFinished / (double) TIMER_TICK);
                timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));
            }

            @Override
            public void onFinish() {
                gameTimer = null;
                timeRemaining = 0;
                timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));
                endGame();
            }
        };
        gameTimer.start();
    }

    /**
     * Stops the timers and clears the board. Safe to call more than once.
     */
    public void stopGame() {
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
    }

    /** Starts the repeating mole task. */
    private void startMoleLoop() {
        isGameRunning = true;
        moleHandler.removeCallbacks(moleRunnable);
        moleHandler.post(moleRunnable);
    }

    /** Stops the repeating mole task and puts every mole back down. */
    private void stopMoleLoop() {
        isGameRunning = false;
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    /**
     * Brings one mole up.
     *
     * @param index board position between 0 and 8
     */
    private void showMole(int index) {
        if (index < 0 || index >= moles.size()) {
            return;
        }
        hideMole();
        Mole mole = moles.get(index);
        mole.setVisible(true);
        currentMoleIndex = index;
    }

    /** Pushes the current mole down, if there is one. */
    private void hideMole() {
        if (currentMoleIndex < 0 || currentMoleIndex >= moles.size()) {
            currentMoleIndex = -1;
            return;
        }
        moles.get(currentMoleIndex).setVisible(false);
        currentMoleIndex = -1;
    }

    /** Copies the score into the score text view. */
    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }

    /**
     * Handles a tap on one of the holes. Only a tap on a mole that is actually
     * up scores; an empty hole costs nothing.
     *
     * @param index board position that was tapped
     */
    private void onMoleTapped(int index) {
        if (!isGameRunning || index < 0 || index >= moles.size()) {
            return;
        }

        Mole mole = moles.get(index);
        if (!mole.isVisible()) {
            return;
        }

        currentScore++;
        updateScoreText();
        mole.setVisible(false);
        if (currentMoleIndex == index) {
            currentMoleIndex = -1;
        }
    }

    /**
     * Picks a random hole other than the one that was just up.
     *
     * @param excluded the previous hole, or -1 when there was none
     * @return a random valid board index
     */
    private int randomFreeIndex(int excluded) {
        if (moles.size() <= 1) {
            return 0;
        }

        int index;
        do {
            index = random.nextInt(moles.size());
        } while (index == excluded);
        return index;
    }

    /**
     * Ends the round and takes the player to the name/avatar screen.
     */
    private void endGame() {
        stopGame();

        // A Back press can destroy the activity at the same moment the timer ends.
        if (!(context instanceof Activity)) {
            return;
        }
        Activity activity = (Activity) context;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }

        Intent intent = new Intent(context, PlayerActivity.class);
        intent.putExtra(PlayerActivity.EXTRA_FINAL_SCORE, currentScore);
        context.startActivity(intent);
        activity.finish();
    }
}
