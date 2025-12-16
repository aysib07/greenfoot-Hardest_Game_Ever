import greenfoot.*; // import every greefoot function, object etc.

public class CheckPointArea extends Actor
{
    /**
     * Constructor - set the image
     */
    public CheckPointArea() 
    {
        this.setImage(new GreenfootImage("./images/checkPointArea.png"));
    }
    
    /**
     * Methode that is executed all the time as soon as the greenfoot engine is started 
     * and the object was added to the map
     */
    public void act()
    {
        this.setCheckPointLevel();
    }
    
    /**
     * Set the checkPoint level (used in act methode)
     */
    private void setCheckPointLevel()
    {
        if (this.isTouching(Player.class)) {
            Greenfoot.playSound("./sounds/checkPoint.mp3");
            GameVariables.checkPointLevel = GameVariables.selectedlevel; // set the checkPointLevel to current level
            this.getWorld().removeObject(this); // remove checkPoint from map
        }
    }
}