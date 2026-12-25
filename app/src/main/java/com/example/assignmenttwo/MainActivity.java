package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Starting screen of the Whack-A-Mole application.
 *
 * <p>The screen offers the two actions required by the state diagram: start a
 * round or open the leaderboard.</p>
 */
public class MainActivity extends AppCompatActivity {

    /**
     * Sets the content view and installs the supplied banner.
     *
     * @param savedInstanceState state restored after a configuration change
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Opens the game screen when the Play Game button is clicked.
     *
     * @param view the button that was clicked
     */
    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    /**
     * Opens the leaderboard when the Leaderboard button is clicked.
     *
     * @param view the button that was clicked
     */
    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
