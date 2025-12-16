import greenfoot.*; // import every greefoot function, object etc.

public class TargetArea extends Actor
{
    /**
     * Constructor - set the image
     */
    public TargetArea() 
    {
        // show different images in each level
        if (GameVariables.selectedlevel == 1) {
            this.setRotation(0);
            this.setImage(new GreenfootImage("./images/targetArea_tel.png"));
        }
        
        if (GameVariables.selectedlevel == 2 || GameVariables.selectedlevel == 3) {
            this.setRotation(90);
            this.setImage(new GreenfootImage("./images/targetArea_tel.png"));
        }
        
        if (GameVariables.selectedlevel == 4) {
            this.setImage(new GreenfootImage("./images/targetArea_end.png"));
        }
    }
    
    /**
     * Methode that is executed all the time as soon as the greenfoot engine is started 
     * and the object was added to the map
     */
    public void act()
    {
        this.setNextLevel();
    }
    
    /**
     * Set the next level (used in act methode)
     */
    private void setNextLevel()
    {
        // either when the player touches the object or by clicking on it with the mouse (=> cheat)
        if (this.isTouching(Player.class) || Greenfoot.mouseClicked(this)) {
            GameVariables.selectedlevel++; // add 1 to selectedlevel = next level
            GameVariables.completedLevels++; // add 1 to completedLevels = current level
            
            // only play nextLevel sound when it is realy an level
            if (GameVariables.selectedlevel <= GameVariables.maxLevel) {
                Greenfoot.playSound("./sounds/nextLevel.mp3");
            }
            
            Greenfoot.setWorld(new Map());
        }
    }
}