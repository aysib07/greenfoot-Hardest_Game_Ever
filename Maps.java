import greenfoot.*; // import every greefoot function, object etc.

public class Maps
{
    public World map;
    
    /**
     * Constructor - save map object and set bg image
     * 
     * (is inherited to all subclasses)
     */
    public Maps(World map) {
        this.map = map;
        this.map.setBackground(new GreenfootImage("./images/bg.png"));
    }
    
    /**
     * Inherited methode that adds a checkPoint to the map
     */
    public void addCheckPoint(int level, int xCord, int yCord)
    {
        // if the player already collected the checkPoint of the level, don`t add it
        if (GameVariables.checkPointLevel == level) return;
        
        CheckPointArea checkPointArea = new CheckPointArea();
        this.map.addObject(checkPointArea, xCord, yCord);
    }
    
    /**
     * Inherited methode that adds a targetArea to the map
     */
    public void addTargetArea(int xCord, int yCord) 
    {
        TargetArea targetArea = new TargetArea();
        this.map.addObject(targetArea, xCord, yCord);
    }
    
    /**
     * Inherited methode that adds a wall to the map
     */
    public void addWall(int xCord, int yCord, int width, int height)
    {
        // ...(width, height)
        Wall wall = new Wall(width, height);
        this.map.addObject(wall, xCord, yCord);
    }
    
    /**
     * Inherited methode that adds a laser wall to the map
     */
    public void addLaserWall(int xCord, int yCord, int width, int height, int speed)
    {
        // ...(width, height, speed)
        LaserWall laserWall = new LaserWall(width, height, speed);
        this.map.addObject(laserWall, xCord, yCord);
    }
    
    /**
     * Inherited methode that adds a blueDot to the map
     */
    public void addBlueDot(int startXCord, int startYCord, int speed) 
    {
        // ...(speed, rotation, imagePath)
        MovingDots blueDot = new MovingDots(speed, 0, "./images/blueDot.png");
        this.map.addObject(blueDot, startXCord, startYCord);
    }
    
    /**
     * Inherited methode that adds a greenDot to the map
     */
    public void addGreenDot(int startXCord, int startYCord, int speed) 
    {
        // ...(speed, rotation, imagePath)
        MovingDots greenDot = new MovingDots(speed, 90, "./images/greenDot.png");
        this.map.addObject(greenDot, startXCord, startYCord);
    }
    
    /**
     * Inherited methode that adds the player to the map
     */
    public void addPlayer(int startXCord, int startYCord, int steps)
    {
        // ...(steps)
        Player player = new Player(steps);
        this.map.addObject(player, startXCord, startYCord);
    }
    
    /**
     * Inherited methode that adds a growingBarrie to the map
     */
    public void addGrowingBarrier(int xCord, int yCord, int size, int minGrowthSize, int maxGrowthSize, int growthRate)
    {
        // ...(size, minGrowthSize, maxGrowthSize, growthRate)
        GrowingBarrier growingBarrier = new GrowingBarrier(size, minGrowthSize, maxGrowthSize, growthRate);
        this.map.addObject(growingBarrier, xCord, yCord);
    }
    
    /**
     * Inherited methode that adds the frame of walls to the map
     */
    public void addWallFrame()
    {
        // ...(width, height)
        Wall wallLeft = new Wall(20, 400);
        map.addObject(wallLeft, 0, 200);
        
        // ...(width, height)
        Wall wallRight = new Wall(20, 400);
        map.addObject(wallRight, 600, 200);
        
        // ...(width, height)
        Wall wallTop = new Wall(1200, 20);
        map.addObject(wallTop, 0, 0);
        
        // ...(width, height)
        Wall wallBottom = new Wall(1200, 20);
        this.map.addObject(wallBottom, 0, 400);
    }
    
    /**
     * Inherited methode that adds a text as an image to the map
     */
    public void addTextImage(int xCord, int yCord, String text, int size, Color color)
    {
        TextImage textImage = new TextImage(text, size, color);
        this.map.addObject(textImage, xCord, yCord);
    }
    
    /**
     * Inherited methode that shows the current level as an image on the map
     */
    public void showCurrentLevel(int xCord, int yCord)
    {
        String text = "Level " + GameVariables.selectedlevel;
        TextImage textImage = new TextImage(text, 24, Color.WHITE);
        this.map.addObject(textImage, xCord, yCord);
    }
    
    /**
     * Inherited methode that shows the current game time on the map
     */
    public void showGameTime(int xCord, int yCord)
    {
        TimeTracker timeTracker = new TimeTracker();
        this.map.addObject(timeTracker, xCord, yCord);
    }
    
    /**
     * Inherited methode that shows the player health on the map
     */
    public void showPlayerHealth(int xCord, int yCord)
    {
        HealthBar healthBar = new HealthBar();
        this.map.addObject(healthBar, xCord, yCord);
    }
    
    /**
     * Inherited methode that adds a buuton to the map
     */
    public void addButton(int xCord, int yCord, String action)
    {
        Button button = new Button(action);
        this.map.addObject(button, xCord, yCord);
    }
    
    /**
     * Inherited methode that adds an image to the map
     */
    public void addImage(int xCord, int yCord, String imagePath)
    {
        Image image = new Image(imagePath);
        this.map.addObject(image, xCord, yCord);
    }
}