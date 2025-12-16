import greenfoot.*; // import every greefoot function, object etc.

public class Level4 extends Maps 
{
    /**
     * Constructor - build
     */
    public Level4(World map)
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
        this.addWall(0, 300, 90, 10); // left
        this.addWall(120, 0, 10, 250); // left top
        this.addWall(100, 200, 70, 10); // left middle
        this.addWall(180, 200, 90, 10); // left middle
        this.addWall(100, 400, 10, 400); // left bottom
        this.addWall(200, 400, 10, 250); // left bottom right
        this.addWall(300, 100, 10, 190); // middle
        this.addWall(400, 400, 10, 600); // right
        
        // ...(xCord, yCord, width, height, speed)
        this.addLaserWall(70, 300, 50, 10, 45); // left
        this.addLaserWall(200, 102, 10, 186, 40); // middle
        this.addLaserWall(400, 54, 10, 90, 40); // right
        
        // ...(startXCord, startYCord, speed)
        this.addGreenDot(80, 100, 4); // left
        this.addGreenDot(155, 100, 2); // right
        
        // ...(startXCord, startYCord, speed)
        this.addBlueDot(540, 115, 4); // right top
        this.addBlueDot(570, 200, 3); // right middle
        this.addBlueDot(520, 280, 4); // right bottom
        
        
        // ...(xCord, yCord, size, minGrowthSize, maxGrowthSize growthRate)
        this.addGrowingBarrier(300, 290, 10, 30, 135, 1);
        
        // (xCord, yCord)
        this.addTargetArea(530, 340); // orange
        
        // (level, xCord, yCord)
        this.addCheckPoint(4, 150, 350); // grey-blue
    }
}