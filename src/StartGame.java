import Text.*;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class StartGame {
    HangmanArt hangmanArt = new HangmanArt();
    WordBank wordbank = new WordBank();
    Text game = new Game();

    private String randomWord = wordbank.getWord();
    private int lives = 6;
    private int randomWordLength = randomWord.length();
    private ArrayList<String> underlinedWord = new ArrayList<String>();

    public void printUnderline(){
        for(int i=0;i<randomWordLength;i++){
            underlinedWord.add("_");
        }
        for(String underlinedwords : underlinedWord){
            System.out.print(underlinedwords + " ");
        }System.out.println();
    }
    public void printHangman(){
        System.out.println(hangmanArt.getHangmanArt(lives));
    }

}
