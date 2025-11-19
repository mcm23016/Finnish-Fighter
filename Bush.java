public class Bush extends Entity {
    Bush(){
        // Entity Stats
        this.name = "Bush";
        this.health = 1;
        this.attack = 0;

        // Messages to display at beginging and end of ecounter
        startText = """
                You come across a nice looking Bush.
                """;
        endText ="""
                Good job with the Bush!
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
        System.out.println("Why did you punch a bush?");
    }
    
    public void playerAteBerry(Player player){
        System.out.println("Ate a berry! You feel a bit better.");
        player.eatBerry();
    }
    
    public void playerRan(Player player){
        System.out.println("You ran away from " + this.name);
        this.health = 0;
    }

    public void playerWasSilly(Player player){
        System.out.println("While being silly you notice that it is a berry bush! +2 Berries");
        player.collectBerries(2);
        this.health = 0;
    }
}