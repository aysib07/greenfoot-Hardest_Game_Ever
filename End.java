import greenfoot.*; // import every greefoot function, object etc.

public class End extends Maps 
{
    /**
     * Constructor - build
     */
    public End(World map)
    {
        super(map); // add the map to the Maps constructor
        
        this.addWallFrame();
        
        String currentPlayTime = Util.getCurrentPlayTime();
        
        // different title and sound when player died or won
        if (!GameVariables.playerDied) {
            Greenfoot.playSound("./sounds/winning.mp3");
            
            // ...(xCord, yCord, imagePath)
            this.addImage(300, 150, "./images/you_win.png");
        } else {
            Greenfoot.playSound("./sounds/gameOver.mp3");
            
            // ...(xCord, yCord, imagePath)
            this.addImage(300, 170, "./images/game_over.png");
        }
        
        // show different things in middle when player died or won
        if (GameVariables.playerDied) {
            this.addTextImage(300, 220, "Level " + GameVariables.selectedlevel, 28, Color.WHITE);
        } else {
            this.addTextImage(300, 210, "Time\n" +  currentPlayTime , 25, Color.WHITE);
        }
        
        // show last played time only if it given and player does not died
        if (GameVariables.lastWinPlayedTime != "--:--:--" && !GameVariables.playerDied) {
            this.addTextImage(300, 321, "Last Time\n" + GameVariables.lastWinPlayedTime, 17, Color.WHITE);
        }
        
        // ...(xCord, yCord, action)
        this.addButton(300, 270, "playAgain");
    }
}