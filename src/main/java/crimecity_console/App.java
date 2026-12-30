package crimecity_console;
import crimecity_console.ConsoleUI;
import crimecity.game.Game;

public class App 
{
    public static void main( String[] args )
    {
        ConsoleUI ui = new ConsoleUI(new Game());
        ui.start();
    }
}
