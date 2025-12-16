import greenfoot.*; // import every greefoot function, object etc.

public class Map extends World
{
    /**
     * Constructor and main class
     */
    public Map()
    {
        super(600, 400, 1); // set worlds width, height and pixel size
        
        Greenfoot.start(); // start greenfoot engine
        
        // if game is not started; show start screen
        if (!GameVariables.isGameStarted) {
            new Start(this);
            return;
        }
        
        // if the next selected level is higher than levels exist or the player dies; show end screen
        if (GameVariables.selectedlevel > GameVariables.maxLevel || GameVariables.playerDied) {
            GameVariables.gameMusic.stop();
            new End(this);
            return;
        }
        
        // build the level
        switch (GameVariables.selectedlevel) {
            case 1:
                GameVariables.completedLevels = 0;
                GameVariables.checkPointLevel = 0;
                new Level1(this);
                break;
                
            case 2:
                new Level2(this);
                break;
                
            case 3:
                new Level3(this);     
                break;
                
            case 4:
                new Level4(this);      
                break;
        }
    }
}