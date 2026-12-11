package extraPoints;

import java.util.Random;
import java.util.Scanner;

public class WheelOfFortune {
    public static void main(String[] args){
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int attempts = 6;
        int score = 0;
        String[] words = {"JAVA","MINECRAFT","WITCHER","VOLLEYBALL","GYM"};

        int randomNumber = random.nextInt(words.length);
        String secretWord = words[randomNumber];
        int leftLetters = secretWord.length();

        //Desk for start
        boolean[] secretChars = new boolean[secretWord.length()];
        String history = "";
        while (attempts>0 && leftLetters>0) {

            //Show desk
            showInfo(secretWord,secretChars);

            //Mechanism of guessing


            System.out.println("Guess: ");
            String attempt = scanner.nextLine();
            if (attempt.length() == 1 && attempt.charAt(0) >= 'A' && attempt.charAt(0) <= 'Z') {
                if (history.contains(attempt)) {
                    System.out.println("This letter already has been written");
                } else {
                    int opened = revealLetter(secretChars,secretWord,attempt);

                    history += attempt;
                    leftLetters -= opened;

                    if (opened > 0) {
                        score += 10 * opened;
                    } else {
                        attempts--;
                    }
                }
            } else {
                System.out.println("NEED BE BETWEEN A AND Z");
            }
            System.out.println("Score : " + score);
            System.out.println("Attempts: " + attempts);
        }
        showFinal(attempts,leftLetters,score,secretWord);
    }
    public static void showInfo(String secretWord,boolean[] secretChars){
        for (int i = 0; i < secretWord.length(); i++) {
            if(secretChars[i]){
                System.out.print(secretWord.charAt(i) + " ");
            }
            else {
                System.out.print("_ ");
            }
        }
        System.out.println();
    }
    public static void showFinal(int attempts,int leftLetters,int score,String secretWord){
        if(attempts>0 && leftLetters == 0){
            System.out.println("Win");
            System.out.println("Score: " + score);
            System.out.println("Secret word: " +secretWord);
        }
        else {
            System.out.println("lose");
            System.out.println("Score: " + score);
            System.out.println("Secret word: " +secretWord);
        }
    }
    public static int revealLetter(boolean[] secretChars,String secretWord,String attempt){
        int opened = 0;
        for (int i = 0; i < secretWord.length(); i++) {
            if (attempt.charAt(0) == secretWord.charAt(i)) {
                secretChars[i] = true;
                opened++;
            }
        }
        return opened;
    }

}
