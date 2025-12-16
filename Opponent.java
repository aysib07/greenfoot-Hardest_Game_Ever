import greenfoot.*; // import every greefoot function, object etc.

public class Opponent extends Actor
{
    /**
     * Reset the level to the last or to the selected checkPoint level 
     * when player touched an opponent
     * 
     * (can be used by all subclasses)
     */
    public void killPlayer() {
        if (this.isTouching(Player.class)) {
            boolean isPlayerDead = this.isPlayerDead();
            
            // if player has no more hearts, end the game
            if (isPlayerDead) {
                GameVariables.playerDied = true;
                Greenfoot.setWorld(new Map());
                return;
            }
            
            Greenfoot.playSound("./sounds/dying.mp3");
            
            this.removeHearts();
            
            // if player has no checkPoint touched, calculate the current level minus the completed levels;
            // otherwise set the level to selected checkPoint level
            GameVariables.selectedlevel = GameVariables.checkPointLevel == 0 ? GameVariables.selectedlevel -= GameVariables.completedLevels : GameVariables.checkPointLevel;
            Greenfoot.setWorld(new Map());
        }
    }
    
    /**
     * Remove a hearts from players health
     */
    private static void removeHearts()
    {
        int newIndex = GameVariables.playerHealth.length - 1;
        
        String[] newHealth = new String[GameVariables.playerHealth.length - 1];
        
        for (int i = 0; i < (GameVariables.playerHealth.length - 1); i++) {
            newHealth[i] = "❤";
        }
        
        GameVariables.playerHealth = newHealth;
    }
    
    /**
     * Checks if the player has no more hearts
     */
    private static boolean isPlayerDead()
    {
        if ((GameVariables.playerHealth.length - 1) == 0) return true;
        return false;
    }
}