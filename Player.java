import greenfoot.*; // import every greefoot function, object etc.

public class Player extends Actor
{
    private int steps; //how many steps it should move
    
    /**
     * Constructor - set all relevant data, the image and the start alignment depending on level
     */
    public Player(int _steps) 
    {
        this.steps = _steps;
        this.setImage(new GreenfootImage("./images/player.png"));
        
        if (GameVariables.selectedlevel == 1) {
            this.setRotation(0);
        }
        
        if (GameVariables.selectedlevel == 2) {
            this.setRotation(90);
        }
        
        if (GameVariables.selectedlevel == 3) {
            this.setRotation(270);
        }
        
        if (GameVariables.selectedlevel == 4) {
            this.setRotation(180);
        }
    }
    
    /**
     * Methode that is executed all the time as soon as the greenfoot engine is started 
     * and the object was added to the map
     */
    public void act() 
    {
        this.moving();
    }
    
    /**
     * Constrols the moving of the player by keyboard buttons
     */
    private void moving()
    {
        // move up
        if (Greenfoot.isKeyDown("w") || Greenfoot.isKeyDown("up")) {
            this.setRotation(180);
            this.setLocation(this.getX(), this.getY() - this.steps);
        }
        
        // move down
        if (Greenfoot.isKeyDown("s") || Greenfoot.isKeyDown("down")) {
            this.setRotation(0);
            this.setLocation(this.getX(), this.getY() + this.steps);
        }
        
        // move left
        if (Greenfoot.isKeyDown("a") || Greenfoot.isKeyDown("left")) {
            this.setRotation(90);
            this.setLocation(this.getX() - this.steps, this.getY());
        }
        
        // move right
        if (Greenfoot.isKeyDown("d") || Greenfoot.isKeyDown("right")) {
           this.setRotation(270);
           this.setLocation(this.getX() + this.steps, this.getY()); 
        }
    }
}