import greenfoot.*; // import every greefoot function, object etc.

public class Start extends Maps
{
    /**
     * Constructor - build
     */
    public Start(World map)
    {
        super(map); // add the map to the Maps constructor
        
        // ...(xCord, yCord, imagePath)
        this.addImage(300, 170, "./images/logo.png");
        
        this.addWallFrame();
        
        // ...(xCord, yCord, action)
        this.addButton(300, 300, "start");
    }
}