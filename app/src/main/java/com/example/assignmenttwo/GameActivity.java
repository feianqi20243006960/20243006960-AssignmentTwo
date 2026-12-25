package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Hosts the 3 x 3 game board and delegates the game rules to {@link GameLogic}.
 *
 * <p>This activity deliberately contains no timing or scoring logic. Its job is
 * to collect the nine supplied hole views and give them to a {@code GameLogic}
 * instance.</p>
 */
public class GameActivity extends AppCompatActivity {

    /** The nine hole views in board order, top row first. */
    private static final int[] MOLE_VIEW_IDS = {
            R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
            R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
            R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09
    };

    private GameLogic gameLogic;

    /**
     * Inflates the board, hands its views to the game logic and starts the round.
     *
     * @param savedInstanceState state restored after a configuration change
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        ArrayList<ImageView> moleViews = new ArrayList<>(MOLE_VIEW_IDS.length);
        for (int viewId : MOLE_VIEW_IDS) {
            moleViews.add(findViewById(viewId));
        }

        TextView scoreText = findViewById(R.id.tv_score_text);
        TextView timerText = findViewById(R.id.tv_timer_text);

        gameLogic = new GameLogic(this, moleViews, scoreText, timerText);
        gameLogic.startGame();
    }

    /**
     * Stops the repeating mole task if the activity is destroyed early, for
     * example when the player presses Back during a round.
     */
    @Override
    protected void onDestroy() {
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
        super.onDestroy();
    }
}
