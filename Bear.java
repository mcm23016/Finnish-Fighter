public class Bear extends Entity {
    Bear(){
        // Entity Stats
        this.name = "Bear";
        this.health = 300;
        this.attack = 1000;

        // Messages to display at beginging and end of ecounter
        startText = """
                Next you come across a Bear eating berries.
                """;
        endText ="""
                You survived a Bear!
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
        System.out.println("WHY WOULD YOU PUNCH A BEAR?!?");
        System.out.println("Bear absolutely mauls you!");
        player.takeDamage(this.attack);
    }
    
    public void playerAteBerry(Player player){
        System.out.println("Ate a berry! You feel better.");
        player.eatBerry();
        System.out.println("The Bear noticed you eating a berry and approves.");
        System.out.println("Bear helps you become a true warrior.");
        player.setAttack(30);
    }
    
    public void playerRan(Player player){
        System.out.println("You ran away from " + this.name);
        this.health = 0;
    }

    public void playerWasSilly(Player player){
        System.out.println("The Bear notices you being silly.");
        System.out.println("Bear absolutely mauls you!");
        player.takeDamage(this.attack);
    }
}