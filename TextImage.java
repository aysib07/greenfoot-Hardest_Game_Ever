import greenfoot.*; // import every greefoot function, object etc.

public class TextImage extends Actor
{
    private String text;
    private int size;
    private Color color;
    
    /**
     * Constructor - set the relevant data
     */
    public TextImage(String _text, int _size, Color _color)
    {
        this.text = _text;
        this.size = _size;
        this.color = _color;
    }
    
    /**
     * Methode that is executed all the time as soon as the greenfoot engine is started 
     * and the object was added to the map
     */
    public void act()
    {
        this.showTextImageOnMap();
    }
    
    /**
     * Shows the text on the map (used in act methode)
     */
    private void showTextImageOnMap()
    {
        this.setImage(new GreenfootImage(this.text, this.size, this.color, new Color(0, 0, 0, 0)));
    }
}