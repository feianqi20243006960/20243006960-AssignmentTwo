package com.example.assignmenttwo;

import android.graphics.drawable.Drawable;

/**
 * Immutable record of one completed game.
 *
 * <p>A player consists of the name entered on {@code PlayerActivity}, the
 * selected avatar image, and the score from the round.</p>
 */
public class Player {

    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    /**
     * Creates a finished game record.
     *
     * @param name   the name entered by the player
     * @param avatar the selected avatar image
     * @param score  the score achieved in the round
     */
    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    /**
     * @return the player's entered name
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * @return the selected avatar image
     */
    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    /**
     * @return the player's score
     */
    public int getPlayerScore() {
        return playerScore;
    }
}
