import greenfoot.*; // import every greefoot function, object etc.

public class Wall extends Opponent
{
    private int width;
    private int height;
    
    /**
     * Constructor - set all relevant data and the image
     */
    public Wall(int _width, int _height) 
    {
        this.width = _width;
        this.height = _height;
    
        GreenfootImage image = new GreenfootImage("./images/blackWall.png");
        image.scale(this.width, this.height);
        this.setImage(image);
    }
    
    /**
     * Methode that is executed all the time as soon as the greenfoot engine is started 
     * and the object was added to the map
     */
    public void act()
    {
        this.killPlayer(); // inherited methode from Opponent class
    }
}