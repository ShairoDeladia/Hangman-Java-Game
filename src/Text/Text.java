package Text;

public abstract class Text {
    
    public abstract String welcomeMessage();

    public abstract String getUserInput();

    public String missedMessage(String gameUserInput){
        return gameUserInput + " is not in the word.";
    }

    public String winMessage(){
        return "You win!";
    }

    public String loseMessage(){
        return "You lost!";
    }

    public String invalidInputMessage(){
        return "Invalid. Input must be p or q.";
    }

    public String invalidInputSize(){
        return "Invalid. Input must be one letter only.";
    }

    public String invalidInputFormat(){
        return "Invalid. Input must be letter.";
    }

    public String exitMessage(){
        return "Thank you for playing!";
    }
    
}