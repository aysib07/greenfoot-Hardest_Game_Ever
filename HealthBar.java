import greenfoot.*; // import every greefoot function, object etc.

public class HealthBar extends Actor
{
    /**
     * Constructor
     */
    public HealthBar()
    {
        
    }
    
    /**
     * Methode that is executed all the time as soon as the greenfoot engine is started 
     * and the object was added to the map
     */
    public void act()
    {
        this.showHealthBar();
    }
    
    /**
     * Shows the player health (used in act methode)
     */
    private void showHealthBar()
    {
        String health = Util.getPlayerHealth();
        this.setImage(new GreenfootImage(health, 24, Color.PINK, new Color(0, 0, 0, 0)));
    }
}