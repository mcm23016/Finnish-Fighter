/**
 * Title: Finnish Fighter
 * Author: Ian McMaster
 */
import java.util.Scanner;

public class Main {

    // Create ONE scanner shared by the whole program
    private static final Scanner input = new Scanner(System.in);
    private static Player player = new Player();

    // Clear screen for inbetween encounters
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void waitForInput(String prompString){
        // This allows for the text to pause for a bit. Also keeps the screen cleaner.
        System.out.println("\n"+ prompString);
        input.nextLine();
        clearScreen();
    }

    public static void encounter(Entity encounterEntity) {
        System.out.println(encounterEntity.getStartText()); 
        // While both the encounter entity and player are alive, loop though gameplay.
        while (encounterEntity.getHealth() > 0 && player.getHealth() > 0){
            System.out.println("""
                    What would you like to do?
                    - Punch
                    - Eat Berry
                    - Run
                """
            );
            String userInput = input.nextLine();
            switch (userInput.toUpperCase()) {
                case "PUNCH":
                    encounterEntity.gotPunched(player);
                    break;
                case "EAT BERRY":
                    encounterEntity.playerAteBerry(player);
                    break;
                case "RUN":
                    encounterEntity.playerRan(player);
                    break;
                default:
                    System.out.println("That was not an option silly.");
                    encounterEntity.playerWasSilly(player);
            }
        }
        
        // Checks to see if the reason the while loop ended was because the player died.
        if (player.getHealth() > 0) {
            System.out.println(encounterEntity.getEndText());
        } else {
            System.out.println("""
                You died :(

                Guess you didn't have enough sisu...
                """
            );
        }

        waitForInput("Push Enter to Continue");

    }

    public static void main(String[] args) {

        // Title
        clearScreen();
        System.out.println("""
            ===================
            = Finnish Fighter =
            ==================="""
        );
    
        // Push to Start
        waitForInput("Push Enter to Start!");

        // Introduction
        System.out.println("""
            Far away, in a very Finnish land...
            There was a fighter, ready to prove
            that he had all the sisu he needed.
            No one believeed him, so he set out
            into the woods to prove them all
            wrong. This is where the story starts."""
        );

        // Push to Continue
        waitForInput("Push Enter to Continue:");


        // All the encounters. If the player health is greater than 0 (meaning they are alive), start next encounter.

        // First Encounter (Gnome)
        if (player.getHealth() > 0) encounter(new Gnome());

        // Second Encounter (Freezing Wind)
        if (player.getHealth() > 0) encounter(new FreezingWind());
        
        // Third Encounter (Bigger Gnome)
        if (player.getHealth() > 0) encounter(new BiggerGnome());

        // Fourth Encounter (Bush)
        if (player.getHealth() > 0) encounter(new Bush());

        // Fifth Encounter (Bear)
        if (player.getHealth() > 0)encounter(new Bear());

        // Final Encounter (Spider)
        if (player.getHealth() > 0) encounter(new Spider());

        
        // Final Message to Player
        if (player.getHealth() > 0){ 
            System.out.println("""
                You came out of the forest as a victor.
                You truly have all the sisu you need!
                Good job! You made mummo proud!"""
            );

            waitForInput("Push Enter to Finish!");
        }

        
    }
    
}
