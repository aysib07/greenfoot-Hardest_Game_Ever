import greenfoot.*; // import every greefoot function, object etc.

public class Level2 extends Maps
{
    /**
     * Constructor - build
     */
    public Level2(World map)
    {
        super(map); // add the map to the Maps constructor
        
        // ...(xCord, yCord)
        this.showGameTime(535, 25);
        
        // ...(xCord, yCord)
        this.showCurrentLevel(535, 45);
        
        // ...(xCord, yCord)
        this.showPlayerHealth(300, 25);
        
        // ...(xCord, yCord, steps)
        this.addPlayer(540, 80, 3);
        
        this.addWallFrame();
        
        // ...(xCord, yCord, width, height)
        this.addWall(0, 230, 450, 100); // right
        this.addWall(430, 400, 100, 500); // left
        
        // ...(startXCord, startYCord, speed)
        this.addBlueDot(260, 220, 3);
        
        // ...(startXCord, startYCord, speed)
        this.addGreenDot(170, 370, 2); // left
        this.addGreenDot(430, 100, 3); // right
        
        // ...(xCord, yCord)
        this.addTargetArea(60, 335); // orage
        
        // ...(level, xCord, yCord)
        this.addCheckPoint(2, 60, 60); // grey-blue
    }
}