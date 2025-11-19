public class FreezingWind extends Entity {
    FreezingWind(){
        // Entity Stats
        this.name = "Freezing Wind";
        this.health = 1;
        this.attack = 10;

        // Messages to display at beginging and end of ecounter
        startText = """
                It gets kinda chilly, really chilly!
                """;
        endText ="""
                You found a cave and beat the Freezing Wind! Adapt, Improvise, Overcome!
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
        System.out.println("You can't really punch the wind.");
        System.out.println("The wind feels extra cold and hurts you.");
        player.takeDamage(this.attack);
    }
    
    public void playerAteBerry(Player player){
        System.out.println("Ate a berry! Your health goes up.");
        player.eatBerry();
        System.out.println("The wind feels extra cold and hurts you.");
        player.takeDamage(this.attack);
    }
    
    public void playerRan(Player player){
        System.out.println("You ran away from " + this.name);
        this.health = 0;
    }

    public void playerWasSilly(Player player){
        System.out.println("The wind feels extra cold and hurts you.");
        player.takeDamage(this.attack);
    }
}