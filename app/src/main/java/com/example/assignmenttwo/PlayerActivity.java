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
import androidx.core.content.ContextCompat;

/**
 * Lets the player attach a name and an avatar colour to the score just
 * achieved, then submits the result to the shared {@link Leaderboard}.
 */
public class PlayerActivity extends AppCompatActivity {

    /** Intent extra carrying the score from {@code GameActivity}. */
    public static final String EXTRA_FINAL_SCORE = "com.example.assignmenttwo.FINAL_SCORE";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    /**
     * Reads the score, displays it and prepares validation for the form.
     *
     * @param savedInstanceState state restored after a configuration change
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));

        leaderboardInstance = Leaderboard.getInstance();
    }

    /**
     * Validates the form, creates a {@link Player} and opens the leaderboard.
     *
     * @param view the Submit button that was clicked
     */
    public void onclickSubmit(View view) {
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            et_playername.setError(getString(R.string.error_name_required));
            et_playername.requestFocus();
            return;
        }

        int selectedRadioId = rg_avatar.getCheckedRadioButtonId();
        if (selectedRadioId == View.NO_ID) {
            Toast.makeText(this, R.string.error_avatar_required, Toast.LENGTH_SHORT).show();
            return;
        }

        int avatarResourceId = getAvatarResource(selectedRadioId);
        if (avatarResourceId == 0) {
            return;
        }

        Drawable avatar = ContextCompat.getDrawable(this, avatarResourceId);
        Player player = new Player(name, avatar, finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }

    /**
     * Maps a selected radio button to one of the supplied mole avatars.
     *
     * @param radioButtonId checked radio button id
     * @return avatar drawable resource, or 0 if the id is not a colour option
     */
    private int getAvatarResource(int radioButtonId) {
        if (radioButtonId == R.id.rb_grey) {
            return R.drawable.img_grey_mole;
        }
        if (radioButtonId == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        }
        if (radioButtonId == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        }
        if (radioButtonId == R.id.rb_green) {
            return R.drawable.img_green_mole;
        }
        if (radioButtonId == R.id.rb_purple) {
            return R.drawable.img_purple_mole;
        }
        if (radioButtonId == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        }
        return 0;
    }
}
