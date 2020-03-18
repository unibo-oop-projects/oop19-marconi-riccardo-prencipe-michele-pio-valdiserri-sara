package view.sceneLoader;

public enum FXMLPath {
	/**
     * Fields to manage the three panel of the game.
     */
    GAME("Game"), 
    
    HIGHSCORE("HighScore"),
    
    MAINMENU("MainMenu"),
    
    HOWTOPLAY("HowToPlay"),
    
    MODE("ModeSelection");

  /**
   * This fields save the generic path of the scene.
   */
  private final String name;
  private final String path = "/view/scenes/";
  private final String extension = ".fxml";

  /**
   * Constructor of the class, save the name of the scene.
   * @param nameScene of the scene to upload.
   */
  FXMLPath(final String nameScene) {
    this.name = nameScene;
  }

  /**
   * Create the true path of the scene.
   * @return path of the scene to upload.
   */
  public String getPath() {
    return this.path + this.name + this.extension;
  }
}
