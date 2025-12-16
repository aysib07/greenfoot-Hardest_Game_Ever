import greenfoot.*; // import every greefoot function, object etc.

public class Level1 extends Maps
{
    /**
     * Constructor - build
     */
    public Level1(World map)
    {
        super(map); // add the map to the Maps constructor
        
        // ...(xCord, yCord)
        this.showGameTime(535, 25);
        
        // ...(xCord, yCord)
        this.showCurrentLevel(535, 45);
        
        // ...(xCord, yCord)
        this.showPlayerHealth(300, 25);

        // ...(xCord, yCord, steps)
        this.addPlayer(50, 50, 3);
        
        this.addWallFrame();
        
        // ...(xCord, yCord, width, height)
        this.addWall(150, 0, 100, 550); // left top
        this.addWall(400, 600, 100, 600); // right bottom
        
        // ...(startXCord, startYCord, speed)
        this.addBlueDot(215, 150, 3); // top
        this.addBlueDot(270, 230, 3); // middle
        this.addBlueDot(90, 325, 4); // bottom
    
        // ...(xCord, yCord)
        this.addTargetArea(520, 340);
    }
}