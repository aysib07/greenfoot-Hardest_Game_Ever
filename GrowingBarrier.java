import greenfoot.*; // import every greefoot function, object etc.

public class GrowingBarrier extends Opponent
{
    private int size; // start size
    private int minGrowthSize; // the minimum grow size
    private int maxGrowthSize; // the maximum grow size
    private int growthRate; // how fast the it should grow
    private boolean growing = true; // wether it enlarges or reduces
    private GreenfootImage image;
    
    /**
     * Constructor - set all relevant data and the image
     */
    public GrowingBarrier(int _size, int _minGrowthSize, int _maxGrowthSize, int _growthRate) 
    {
        this.size = _size;
        this.minGrowthSize = _minGrowthSize;
        this.maxGrowthSize = _maxGrowthSize;
        this.growthRate = _growthRate;
        this.image = new GreenfootImage("./images/growingBarrier.png");
        this.setImage(this.image);
    }
    
    /**
     * Methode that is executed all the time as soon as the greenfoot engine is started 
     * and the object was added to the map
     */
    public void act()
    {
        this.doGrowing();
        this.killPlayer(); // inherited methode from Opponent class
    }
    
    /**
     * Enlarges or reduces the object (used in act methode)
     */
    private void doGrowing()
    {
        // if it should to grow
        if (this.growing) {
            this.size += this.growthRate; // enlarges image size by the given growth rate
            
            // checks whether one of the following conditions applies:
            // size of the object reaches the maximum grow size
            // or it touches a wall
            // or it touches a checkPointArea
            // or it touches a targetArea
            // or it touches a growingBarrier
            // if one of these conditions applies, stop the growth and reduces
            if (this.size >= this.maxGrowthSize 
                || this.isTouching(Wall.class) 
                || this.isTouching(CheckPointArea.class)
                || this.isTouching(TargetArea.class)
                || this.isTouching(GrowingBarrier.class)
            ) {
                this.growing = false;
            }
        } 
        // if it should to reduce
        else {
            this.size -= this.growthRate; // reduces image size by the given growth rate
            
            // if size reaches the minimum grow size, start growing again
            if (this.size <= this.minGrowthSize) {
                this.growing = true;
            }
        }
        
        // ...(width, height)
        this.image.scale(this.size, this.size); // set the new size
        this.setImage(this.image);
    }
}