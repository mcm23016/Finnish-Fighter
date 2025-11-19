public class Gnome extends Entity {
    Gnome(){
        // Entity Stats
        this.name = "Gnome";
        this.health = 20;
        this.attack = 1;

        // Messages to display at beginging and end of ecounter
        startText = """
                You ran into a Gnome. He looks pretty weird.
                """;
        endText ="""
                You beat up a Gnome. Congrats?
                """;
    }

    // All the special actions of the specific entity.
    public String getStartText(){
        return startText;
    }

    public String getEndText(){
        return endText;
    }

    public void gotPunched(Player player){
        System.out.println("You punched " + this.name);
        this.takeDamage(player.attack);
        System.out.println(this.name + " punched you back");
        player.takeDamage(this.attack);
    }
    
    public void playerAteBerry(Player player){
        System.out.println("Ate a berry! Your health goes up.");
        player.eatBerry();
    }
    
    public void playerRan(Player player){
        System.out.println("You ran away from " + this.name);
        System.out.println("The Gnome just followed you.");
    }

    public void playerWasSilly(Player player){
        System.out.println("The Gnome punched you for no reason.");
        player.takeDamage(this.attack);
    }
}