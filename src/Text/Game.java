package Text;

public class Game extends Text {

    @Override
    public String welcomeMessage(){
        return "Game started!";
    }

    @Override
    public String getUserInput(){
        return "Enter a letter: ";
    }

}
