import greenfoot.*; // import every greefoot function, object etc.

public class LaserWall extends Opponent
{
    private int speed; // how fast it should disappear or appear
    private int width;
    private int height;    
    private int wallAppearCount; // counter of appearing
    private boolean wallAppear = true; // wether it disappeared or appeared
    private GreenfootImage image;
    
    /**
     * Constructor - set all relevant data and the image
     */
    public LaserWall(int _width, int _height,int _speed) 
    {
        this.speed = _speed;
        this.width = _width;
        this.height = _height;
        this.image = new GreenfootImage("./images/laserWall.png");
        this.image.scale(this.width, this.height);
        this.setImage(this.image);
    }
    
    /**
     * Methode that is executed all the time as soon as the greenfoot engine is started 
     * and the object was added to the map
     */
    public void act()
    {
        this.animation();
        
        // only kill the player when the wall is appeared
        if (this.wallAppear) {
            this.killPlayer(); // inherited methode from Opponent class
        }
    }
    
    /**
     * Let the wall disappear or appear (used in act methode)
     */
    private void animation()
    {
        if (this.wallAppear) {
            this.wallAppearCount++; // increase the counter for the appearance
            
            // when the counter reaches or exceeds the speed, let the wall disappear
            if (this.wallAppearCount >= this.speed) {
                this.wallAppear = false;
                this.image.setTransparency(0); // set the transparency of the image to 0% (invisible) = disappear
            }
        } else {
            this.wallAppearCount--; // decrease the counter for the appearance
            
            // when the counter reaches 0 or less, let the wall appear again
            if (this.wallAppearCount <= 0) {
                this.wallAppear = true;
                this.image.setTransparency(255); // set the transparency of the image to 100% (visible) = appear
            }
        }
    }
}