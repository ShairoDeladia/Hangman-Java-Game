import Text.*;
import java.util.*;
public class Main{
    public static void main(String[] args) {
        
        Text menu = new Menu();
        Text game = new Game();
        StartGame startGame = new StartGame();

        String menuUserInput;

        System.out.print(menu.welcomeMessage());
        try(Scanner scanner = new Scanner(System.in)){
            do { 
                System.out.print(menu.getUserInput());
                menuUserInput = scanner.nextLine().toLowerCase();

                switch(menuUserInput){
                    case "p" -> {
                        System.out.println(game.welcomeMessage());
                        startGame.printHangman();
                        startGame.printUnderline();
                    }
                    case "q" -> System.out.println(menu.exitMessage());
                    default -> System.out.println(menu.invalidInputMessage());
                }

            } while (!menuUserInput.equals("q"));
        }
    }
}