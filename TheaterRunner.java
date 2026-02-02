import org.code.theater.*;

public class TheaterRunner {
  public static void main(String[] args) {

    /**
   * Main method
   * Preconditions: None
   * Postconditions: Creates scene objects and plays them in order
   */
    ThisYear thisYear = new ThisYear();

    //Create scene
        LastYear lastYear = new LastYear();

  /**
   * Controls the full scene sequence
   * Preconditions: Audio file and images must exist
   * Postconditions: Plays music and displays title, images, and end screen
   */
    thisYear.drawScene();

    lastYear.drawScene();
 
    // Play scenes
    
    Theater.playScenes(lastYear, thisYear);
    
  }
}