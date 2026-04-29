import java.util.Scanner;
import java.util.Random;

public class App {
    public static void main(String[] args) {
        russianRoulette();
    }

    public static void russianRoulette() {
        // Some initial setup
        Scanner input = new Scanner(System.in);
        int playerCount = 0;
        String[] playerNames = new String[4];
            System.out.println("Welcome gamblers...\n to... \n __________                    .__                __________             .__          __    __          \n" + //
                                "\\______   \\__ __  ______ _____|__|____    ____   \\______   \\ ____  __ __|  |   _____/  |__/  |_  ____  \n" + //
                                " |       _/  |  \\/  ___//  ___/  \\__  \\  /    \\   |       _//  _ \\|  |  \\  | _/ __ \\   __\\   __\\/ __ \\ \n" + //
                                " |    |   \\  |  /\\___ \\ \\___ \\|  |/ __ \\|   |  \\  |    |   (  <_> )  |  /  |_\\  ___/|  |  |  | \\  ___/ \n" + //
                                " |____|_  /____//____  >____  >__(____  /___|  /  |____|_  /\\____/|____/|____/\\___  >__|  |__|  \\___  >\n" + //
                                "        \\/           \\/     \\/        \\/     \\/          \\/                       \\/                \\/ \n\n\n");
            
            
            // Starts gathering player count and names

            System.out.println("You need at least two players to gamble...\nwhat is the name of the first player?\n");
            String firstPlayer = input.nextLine();
            playerCount++;
            playerNames[0] = firstPlayer;
            System.out.println("\nGreat... " + firstPlayer + ", now... what is the name of the second gambler?\n");
            String secondPlayer = input.nextLine();
            playerCount++;
            playerNames[1] = secondPlayer;
            System.out.println("\nNow we can start gambling our lifes... or do you wish to add another gambler?\n - Yes\n - No\n");
            String playerAnswer = input.nextLine();
            while (true) {
                if (playerAnswer.equals("Yes")) {
                        
                        System.out.println("I see... then what is the name of the third gambler?\n");
                        String thirdPlayer = input.nextLine();
                        playerCount++;
                        playerNames[2] = thirdPlayer;
                        System.out.println("\nNow we can start gambling our lifes... or do you wish to add another gambler?\n - Yes\n - No\n");
                        playerAnswer = input.nextLine();
                            if (playerAnswer.equals("Yes")) {
                                System.out.println("\nA full table... tell me... what is the name of the forth gambler?\n");
                                String forthPlayer = input.nextLine();
                                playerCount++;
                                playerNames[3] = forthPlayer;
                                System.out.println("\nFour people gambling their lifes away for nothing... this is gonna be interesting, lets start...\n");
                                break;
                            }else if (playerAnswer.equals("No")){
                                System.out.println("\nThree gamblers it is, lets start...\n");
                                break;
                            }else {
                                System.out.println("\nStop mumbling and choose already...\n");
                                playerAnswer = input.nextLine();
                            }
                }else if (playerAnswer.equals("No")){
                    System.out.println("\nA duel... exciting nonetheless, lets start...\n");
                    break;
                }else {
                    System.out.println("\nStop mumbling and choose already...\n");
                    playerAnswer = input.nextLine();
                }
            }

            // Game starts
            System.out.println("The gamblers at the table are: ");
            for ( int i = 0; i < playerCount; i++) {
                System.out.println("- "+ playerNames[i] +"\n");
            }
            Random rand = new Random();
            int playerTurn = rand.nextInt(playerCount);
            System.out.println("The first one to go will be..." + playerNames[playerTurn]+ "\n Pull the trigger...");
            int pullingTrigger = rand.nextInt(5);
            if (pullingTrigger == 4) {
                System.out.println("  (                                 _\n" + //
                                        "   )                               /=>\n" + //
                                        "  (  +____________________/\\/\\___ / /|\n" + //
                                        "   .''._____________'._____      / /|/\\\n" + //
                                        "  : () :              :\\ ----\\|    \\ )\n" + //
                                        "   '..'______________.'0|----|      \\\n" + //
                                        "                    0_0/____/        \\\n" + //
                                        "                        |----    /----\\\n" + //
                                        "                       || -\\\\ --|      \\\n" + //
                                        "                       ||   || ||\\      \\\n" + //
                                        "                        \\\\____// '|      \\\n" + //
                                        "Bang! Bang!                     .'/       |\n" + //
                                        "                               .:/        |\n" + //
                                        "                               :/_________|");
                System.out.println("\n...\n One less at the table...\n Next one...");

            } else {
                System.out.println("                                    _\n" + //
                                        "                                   /=>\n" + //
                                        "     +____________________/\\/\\___ / /|\n" + //
                                        "   .''._____________'._____      / /|/\\\n" + //
                                        "  : () :              :\\ ----\\|    \\ )\n" + //
                                        "   '..'______________.'0|----|      \\\n" + //
                                        "                    0_0/____/        \\\n" + //
                                        "                        |----    /----\\\n" + //
                                        "                       || -\\\\ --|      \\\n" + //
                                        "                       ||   || ||\\      \\\n" + //
                                        "                        \\\\____// '|      \\\n" + //
                                        " Click!                         .'/       |\n" + //
                                        "                               .:/        |\n" + //
                                        "                               :/_________|");
                System.out.println("...\nA soothing sound... isn't it?\n Next...");
            }

        }
    }