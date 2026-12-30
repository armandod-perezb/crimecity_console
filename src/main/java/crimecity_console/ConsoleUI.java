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
    
    
}
