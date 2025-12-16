import greenfoot.*; // import every greefoot function, object etc.

public class MovingDots extends Opponent
{
    private int speed; // how fast it should move
    private int rotation; // the alignment/roation

    /**
     * Constructor - set all relevant data and the image
     */
    public MovingDots(int _speed, int _rotation, String _imagePath) 
    {
        this.speed = _speed;
        this.rotation = _rotation;
        this.setRotation(this.rotation);
        this.setImage(new GreenfootImage(_imagePath));
    }
    
    /**
     * Methode that is executed all the time as soon as the greenfoot engine is started 
     * and the object was added to the map
     */
    public void act() 
    {
        this.doMoving();
        this.killPlayer(); // inherited methode from Opponent class
    }
    
    /**
     * Move in a certain direction (used in act methode)
     */
    private void doMoving()
    {
        // checks whether one of the following conditions applies:
        // the rotation is 0 and it touched the the right or left border of the world
        // or the rotation is 90 and it touched the the top or bottom border of the world
        // or it touches a wall
        // or it touches a targetArea
        // or it touches a checkPointAre
        // or it touches a growingBarrier
        // if one of these conditions applies, reverse the direction
        if(
            (this.rotation == 0 && (
                this.getX() == (this.getWorld().getWidth() - 10) 
                || this.getX() <= 10
            ))
            || 
            (this.rotation == 90 && (
                this.getY() == (this.getWorld().getHeight() - 10) 
                || this.getY() <= 10
            ))
            || this.isTouching(Wall.class)
            || this.isTouching(TargetArea.class)
            || this.isTouching(CheckPointArea.class)
            || this.isTouching(GrowingBarrier.class)
        ) {
            this.speed = -this.speed;
        }
        
        move(this.speed); // move it with the given speed
    }
}