import Text.*;
import java.util.ArrayList;

public class StartGame {
    HangmanArt hangmanArt = new HangmanArt();
    WordBank wordbank = new WordBank();
    Text game = new Game();

    private String randomWord = wordbank.getWord();
    private int lives = 6;
    private int randomWordLength = randomWord.length();
    private ArrayList<String> underlinedWord = new ArrayList<>();
    
    public void restartGame(){
        lives = 6;
        randomWord = wordbank.getWord();
        underlinedWord.clear();
        randomWordLength = randomWord.length();
    }

    public void setupUnderline(){
        for(int i=0;i<randomWordLength;i++){
            underlinedWord.add("_");
        }
    }

    public void printUnderline(){
        
        for(String underlinedwords : underlinedWord){
            System.out.print(underlinedwords + " ");
        }System.out.println();
    }

    public void printHangman(){
        System.out.print(hangmanArt.getHangmanArt(lives));
    }

    public boolean validateGameUserInput(String gameUserInput){
        if(gameUserInput.length()==1){
            if(Character.isLetter(gameUserInput.charAt(0))){
                return true;
            }else{
                System.out.println(game.invalidInputFormat());
                return false;
            }
        }else{
            System.out.println(game.invalidInputSize());
            return false;
        }
    }

    public boolean checkGameUserInput(String gameUserInput){
        return randomWord.contains(String.valueOf(gameUserInput));
    }

    public void replaceUnderlinedWord(String gameUserInput){
        for(int i=0;i<randomWordLength;i++){
            if(randomWord.charAt(i)==gameUserInput.charAt(0)){
                underlinedWord.set(i,gameUserInput);
            }
        }
    }

    public boolean checkUnderlinedWord(){
        String underlinedWordString = "";
        for(int i=0;i<randomWordLength;i++){
            underlinedWordString+=underlinedWord.get(i);
        }
        return underlinedWordString.equalsIgnoreCase(randomWord);
    }

    public boolean deductLife(){
        lives--;
        System.out.println(lives + " tries left.");
        return lives > 0;
   }

}
