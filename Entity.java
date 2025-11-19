// This is used to create the player object and all the enemies
abstract public class Entity {
    // Entity Stats
    protected String name;
    protected int health;
    protected int attack;
    
    // Messages to display at beginging and end of ecounter
    protected String startText;
    protected String endText;

    // Actions that every entity (Including Player has)
    public int getHealth(){
        return health;
    }
    
    public void takeDamage(int damageTaken){
        this.health -= damageTaken;
    }
    

    // All the special actions of the specific encounter entity.
    abstract public String getStartText();
    abstract public String getEndText();
    abstract public void gotPunched(Player player);
    abstract public void playerAteBerry(Player player);
    abstract public void playerRan(Player player);
    abstract public void playerWasSilly(Player player);
    
}

