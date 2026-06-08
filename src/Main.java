import Text.*;
import java.util.*;
public class Main{
    public static void main(String[] args) {
        
        Text menu = new Menu();
        Text game = new Game();
        StartGame startGame = new StartGame();

        String menuUserInput;
        String gameUserInput;

        System.out.print(menu.welcomeMessage());
        try(Scanner scanner = new Scanner(System.in)){
            do { 
                System.out.print(menu.getUserInput());
                menuUserInput = scanner.nextLine().toLowerCase();

                switch(menuUserInput){
                    case "p" -> {
                        
                        startGame.setupUnderline();
                        System.out.println(game.welcomeMessage());
                        while (true) { 
                            startGame.printHangman();
                            startGame.printUnderline();
                            System.out.print(game.getUserInput());
                            gameUserInput = scanner.nextLine().toLowerCase();
                            if(startGame.validateGameUserInput(gameUserInput)){
                                if(startGame.checkGameUserInput(gameUserInput)){
                                    startGame.replaceUnderlinedWord(gameUserInput);
                                    if(startGame.checkUnderlinedWord()){
                                        System.out.println(game.winMessage());
                                        break;
                                    }
                                }else{
                                    System.out.println(game.missedMessage(gameUserInput));
                                    if(!startGame.deductLife()){
                                        System.out.println(game.loseMessage());
                                        startGame.printHangman();
                                        break;
                                    }
                                }
                            }
                        }
                        startGame.restartGame();
                    }
                    case "q" -> System.out.println(menu.exitMessage());
                    default -> System.out.println(menu.invalidInputMessage());
                }
            } while (!menuUserInput.equals("q"));
        }
    }
}