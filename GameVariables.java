import greenfoot.*;  // import every greefoot function, object etc.

/* global varibales that were inicialized by opening the greenfoot project */
public class GameVariables
{
    public static boolean isGameStarted = false;
    public static long gameStartedAt; // System time in milli seconds
    
    public static String lastWinPlayedTime = "--:--:--";
    
    public static String[] hearts = {"❤","❤","❤","❤","❤","❤","❤","❤","❤"}; // global heart amount
    public static String[] playerHealth = hearts; // health of player
    public static boolean playerDied = false;
    
    public static int maxLevel = 4; // max level to play
    public static int selectedlevel = 1; // the level to play
    public static int completedLevels = 0; // count of levels that the player has already completed
    public static int checkPointLevel = 0; // the level the player has collected the checkpoint from
    
    public static GreenfootSound gameMusic = new GreenfootSound("./music/gameMusic.mp3"); // the background music
}