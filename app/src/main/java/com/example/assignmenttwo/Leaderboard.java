package com.example.assignmenttwo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Singleton high-score table.
 *
 * <p>The table holds at most five players in descending score order. Every
 * finished game is offered to {@link #updateLeaderboard(Player)}; the lowest
 * score is discarded when a sixth player arrives.</p>
 */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;
    private final ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    /** Use {@link #getInstance()} instead of constructing another table. */
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * Returns the single leaderboard shared by all screens.
     *
     * @return the application-wide leaderboard
     */
    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a finished game, sorts the table and keeps only the best five
     * scores.
     *
     * @param newPlayer the player just submitted
     */
    public void updateLeaderboard(Player newPlayer) {
        if (newPlayer == null) {
            return;
        }

        leaderboard.add(newPlayer);
        Collections.sort(leaderboard, new Comparator<Player>() {
            @Override
            public int compare(Player first, Player second) {
                return Integer.compare(second.getPlayerScore(), first.getPlayerScore());
            }
        });

        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    /**
     * Returns the five highest scores. A copy is returned so callers cannot
     * accidentally change the shared table.
     *
     * @return a snapshot of the leaderboard, highest score first
     */
    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }
}
