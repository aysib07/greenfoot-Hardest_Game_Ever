import greenfoot.*; // import every greefoot function, object etc.

public class Level3 extends Maps 
{
    /**
     * Constructor - build
     */
    public Level3(World map)
    {
        super(map); // add the map to the Maps constructor
        
        // ...(xCord, yCord)
        this.showGameTime(535, 25);
        
        // ...(xCord, yCord)
        this.showCurrentLevel(535, 45);
        
        // ...(xCord, yCord)
        this.showPlayerHealth(300, 375);
        
        // ...(xCord, yCord, steps)
        this.addPlayer(50, 350, 3);
        
        this.addWallFrame();
        
        // ...(xCord, yCord, width, height)
        this.addWall(0, 200, 410, 100); // left
        this.addWall(300, 0, 100, 260); // top
        this.addWall(600, 200, 400, 100); // right
        
        // ...(xCord, yCord, size, minGrowthSize, maxGrowthSize growthRate)
        this.addGrowingBarrier(300, 230, 10, 30, 170, 2);
        
        // ...(startXCord, startYCord, speed)
        this.addBlueDot(450, 110, 2);
        
        // ...(startXCord, startYCord, speed)
        this.addGreenDot(150, 80, 5); // left top
        this.addGreenDot(150, 280, 4); // left bottom
        this.addGreenDot(440, 100, 3); // right
        
        // ...(xCord, yCord)
        this.addTargetArea(60, 60); // orange
        
        // ...(level, xCord, yCord)
        this.addCheckPoint(3, 540, 110); // grey-blue
    }
}