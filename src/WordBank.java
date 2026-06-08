import java.util.Random;
public class WordBank {
    private String[] words = {"computer","binary","motherboard","python","intel"};

    public String getWord(){
        Random random = new Random();
        return words[random.nextInt(words.length)];
    }

}
