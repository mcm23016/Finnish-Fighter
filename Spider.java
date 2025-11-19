public class Spider extends Entity {
    Spider(){
        // Entity Stats
        this.name = "Spider";
        this.health = 100;
        this.attack = 10;

        // Messages to display at beginging and end of ecounter
        startText = """
                You come across a massive spider.
                The spider looks at you with a glit in it's eyes.
                """;
        endText ="""
                Good thing you did not trust that spider!
                Spiders are scary!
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
        System.out.println(this.name + " bit you back");
        player.takeDamage(this.attack);
    }
    
    public void playerAteBerry(Player player){
        System.out.println("Ate a berry!");
        player.eatBerry();
        System.out.println(this.name + " bit you!");
        player.takeDamage(this.attack);
    }
    
    public void playerRan(Player player){
        System.out.println("You ran away from " + this.name);
        System.out.println(this.name + " bit you while you tried fleeing!");
        player.takeDamage(this.attack);
    }

    public void playerWasSilly(Player player){
        System.out.println(this.name + " bit you while you tried were silly!");
        player.takeDamage(this.attack);
    }
}