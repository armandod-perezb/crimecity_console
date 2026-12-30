package crimecity_console;

import java.util.Scanner;

import crimecity.game.*;


public class ConsoleUI {
    private final Game game;
    private final Scanner scanner;

    public ConsoleUI(Game game){
        this.game = game;
        this.scanner = new Scanner(System.in);
    }
    
    // Main game loop: reads the player's commands until the game ends
    public void start() {
        System.out.println(game.getIntro());
        while (game.getState() == GameState.RUNNING) {
            System.out.print("> ");
            // The input can be closed (Ctrl+Z or Ctrl+D): we quit the game
            if (!scanner.hasNextLine()) {
                game.quit();
                break;
            }
            String input = scanner.nextLine();

            String message = game.processTurn(input);
            System.out.println(message);
        }
        scanner.close();
    }
}
