import greenfoot.*;  // import every greefoot function, object etc.
import java.text.DecimalFormat; // import the DecimalFormat fuction of the java lib

/* global methode that can be used in all other classes without inicialized it first */
public class Util  
{
    /**
     * Formats the current game time to a String and return it
     */
    public static String getCurrentPlayTime() 
    {
        // calculates the elapsed game time in milliseconds by comparing the current time with the time the game started at
        int gameDuration = (int) (System.currentTimeMillis() - GameVariables.gameStartedAt);
        
        int hours = gameDuration / 3600000; // calculate the hours from the game time (1 hour = 3600000 milliseconds)
        gameDuration -= hours * 3600000; // remove the milliseconds that have already been taken into account for the hours
        
        int minutes = gameDuration / 60000; // calculate the minutes from the game time (1 minute = 60000 milliseconds)
        gameDuration -= minutes * 60000; // remove the milliseconds that have already been taken into account for the minutes
        
        int seconds = gameDuration / 1000; // calculate the seconds from the game time (1 second = 1000 milliseconds)
        
        // format the game time
        return new DecimalFormat("00").format(hours) 
        + ":" 
        + new DecimalFormat("00").format(minutes) 
        + ":" 
        + new DecimalFormat("00").format(seconds) 
        + "h";
    }
    
    /**
     * Formats the player heats to a String and return it
     */
    public static String getPlayerHealth()
    {
        String health = "";
        
        for (int i = 0; i < GameVariables.playerHealth.length; i++) {
            health += GameVariables.playerHealth[i];
        }
        
        return health;
    }
}