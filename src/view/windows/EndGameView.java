package view.windows;

public interface EndGameView {

    /**
     * This method set the final scene into the win scene if the user win the game.
     * 
     * @param score
     */
    void setWin(int score);

    /**
     * This method, contrary to the win, set the scene to 'Game Over' because the
     * user lost the game.
     * 
     * @param score
     */
    void setLost(int score);
}
