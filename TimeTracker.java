import greenfoot.*; // import every greefoot function, object etc.

public class TimeTracker extends Actor
{
    /**
     * Constructor
     */
    public TimeTracker()
    {
        
    }
    
    /**
     * Methode that is executed all the time as soon as the greenfoot engine is started 
     * and the object was added to the map
     */
    public void act()
    {
        this.showGameTime();
    }
    
    /**
     * Shows the current game time on the map (used in act methode)
     */
    private void showGameTime()
    {
        String time = Util.getCurrentPlayTime();
        this.setImage(new GreenfootImage(time, 24, Color.WHITE, new Color(0, 0, 0, 0)));
    }
}