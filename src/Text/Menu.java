package Text;

public class Menu extends Text{

    @Override
    public String welcomeMessage(){
        return """
        *******************
        Welcome to Hangman!
        *******************
        """;
    }

    @Override
    public String getUserInput(){
        return "Please enter p to play and q to quit: ";
    }

}
