package Text;

public abstract class Text {
    
    public abstract String welcomeMessage();

    public abstract String getUserInput();

    public String invalidInputMessage(){
        return "Invalid input!";
    }

    public String exitMessage(){
        return "Thank you for playing!";
    }

}