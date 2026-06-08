public class HangmanArt {
    public String getHangmanArt(int lives){
        return switch(lives){
            case 0 -> 
                """
                _____
                |   ( )
                |   /|\\
                |   / \\
                |
                """;
            case 1 -> 
                """
                _____
                |   ( )
                |   /|\\
                |   /
                |
                """;
            case 2 -> 
                """
                _____
                |   ( )
                |   /|\\
                |
                |
                """;
            case 3 -> 
                """
                _____
                |   ( )
                |   /|
                |
                |
                """;
            case 4 -> 
                """
                _____
                |   ( )
                |    |
                |
                |
                """;
            case 5 -> 
                """
                _____
                |   ( )
                |
                |
                |
                """;
            case 6 -> 
                """
                _____
                |
                |
                |
                |
                """;
            default -> "Invalid Lives.";
        };
    }
    
}
