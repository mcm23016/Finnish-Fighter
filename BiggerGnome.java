public class BiggerGnome extends Entity {
    BiggerGnome(){
        // Entity Stats
        this.name = "Bigger Gnome";
        this.health = 40;
        this.attack = 2;

        // Messages to display at beginging and end of ecounter
        startText = """
                In the cave you find a Bigger Gnome. I think you hurt his brother.
                """;
        endText ="""
                You beat the Bigger Gnome. That was kinda mean.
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
        System.out.println(this.name + " punched you.");
        player.takeDamage(this.attack);
    }
    
    public void playerRan(Player player){
        System.out.println("You ran away from " + this.name);
        System.out.println(this.name + " was faster and punched you!");
        player.takeDamage(this.attack);

    }

    public void playerWasSilly(Player player){
        System.out.println(this.name + " punched you. He had a reason too.");
        player.takeDamage(this.attack);
    }
}