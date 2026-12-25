package com.example.assignmenttwo;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Displays the top five scores in the fixed five-row layout from Appendix A.
 *
 * <p>Rows that do not yet have a player are hidden, which keeps the screen
 * clean at the start of a session while preserving the five-row structure in
 * the XML.</p>
 */
public class LeaderboardActivity extends AppCompatActivity {

    private static final int[] ROW_IDS = {
            R.id.row_leaderboard_1, R.id.row_leaderboard_2, R.id.row_leaderboard_3,
            R.id.row_leaderboard_4, R.id.row_leaderboard_5
    };

    private static final int[] AVATAR_IDS = {
            R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2,
            R.id.iv_leaderboard_avatar3, R.id.iv_leaderboard_avatar4,
            R.id.iv_leaderboard_avatar5
    };

    private static final int[] NAME_IDS = {
            R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2,
            R.id.tv_leaderboard_name3, R.id.tv_leaderboard_name4,
            R.id.tv_leaderboard_name5
    };

    private static final int[] SCORE_IDS = {
            R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2,
            R.id.tv_leaderboard_score3, R.id.tv_leaderboard_score4,
            R.id.tv_leaderboard_score5
    };

    /**
     * Binds the current high scores to the five fixed rows.
     *
     * @param savedInstanceState state restored after a configuration change
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ArrayList<Player> topScores = Leaderboard.getInstance().getLeaderboard();

        for (int rowIndex = 0; rowIndex < ROW_IDS.length; rowIndex++) {
            LinearLayout row = findViewById(ROW_IDS[rowIndex]);

            if (rowIndex >= topScores.size()) {
                row.setVisibility(View.GONE);
                continue;
            }

            Player player = topScores.get(rowIndex);
            ImageView avatar = findViewById(AVATAR_IDS[rowIndex]);
            TextView name = findViewById(NAME_IDS[rowIndex]);
            TextView score = findViewById(SCORE_IDS[rowIndex]);

            avatar.setImageDrawable(player.getPlayerAvatar());
            name.setText(getString(R.string.leaderboard_entry, player.getPlayerName()));
            score.setText(String.valueOf(player.getPlayerScore()));
            row.setVisibility(View.VISIBLE);
        }
    }
}
