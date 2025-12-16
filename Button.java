import greenfoot.*; // import every greefoot function, object etc.

public class Button extends Actor
{
    private String text;
    private String action; // the action the button will execute by klick it with the mouse
    
    /**
     * Constructor - set the relevant data and image
     */
    public Button(String _action)
    {
        this.action = _action; // saves the action of the button
        this.setImage(this.getButtonImageByAction());
    }
    
    /**
     * Methode that is executed all the time as soon as the greenfoot engine is started 
     * and the object was added to the map
     */
    public void act()
    {
        this.executeAction();
    }
    
    /**
     * Executes the action of the button (used in act methode)
     */
    private void executeAction()
    {
        // only execute this methode when the player clicks the button
        if (!Greenfoot.mouseClicked(this)) return;
        
        switch (this.action) {
            case "playAgain":
                // only add lastWinTime when player did not died
                if (!GameVariables.playerDied) {
                    GameVariables.lastWinPlayedTime = Util.getCurrentPlayTime(); // set the game time to the last played time
                }
                
                // reset global game variables to default
                GameVariables.playerDied = false;
                GameVariables.selectedlevel = 1;
                GameVariables.completedLevels = 0;
                GameVariables.checkPointLevel = 0;
                GameVariables.playerHealth = GameVariables.hearts; 
                
                GameVariables.gameMusic.playLoop();  // start looping background music
                GameVariables.gameStartedAt = System.currentTimeMillis(); // set the time when the game has officaly started
                Greenfoot.setWorld(new Map()); // build an new map
                break;
                
            case "start":
                GameVariables.gameMusic.playLoop();  // start looping background music
            
                GameVariables.isGameStarted = true; // says the system that the game has started
                GameVariables.gameStartedAt = System.currentTimeMillis(); // set the time when the game has started
            
                Greenfoot.setWorld(new Map()); // build an new map
                break;
        }
    }
    
    /**
     * Get the button image of the action
     */
    private GreenfootImage getButtonImageByAction()
    {
        if (this.action == "start") {
            return new GreenfootImage("./images/button_startGame.png");
        }
        
        if (this.action == "playAgain") {
            return new GreenfootImage("./images/button_playAgain.png");
        }
        
        // if the given action is not registrated here return null
        return null;
    }
}