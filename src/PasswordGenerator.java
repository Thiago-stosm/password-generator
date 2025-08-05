import java.util.Random;
import java.util.Scanner;

public class PasswordGenerator {

    private static final String numbers = "0123456789";
    private static final String lower = "abcdefghijklmnopqrstuvwxyz";
    private static final String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String special = "!@#$%&*()-_=+[]{}<>?/|";
    private static final String allChars = numbers + lower + upper + special;
    private Random random = new Random();

    public String generatePassword(int length){
        char[] vector = new char[length];
        vector[0] = numbers.charAt(random.nextInt(numbers.length()));
        vector[1] = lower.charAt(random.nextInt(lower.length()));
        vector[2] = upper.charAt(random.nextInt(upper.length()));
        vector[3] = upper.charAt(random.nextInt(special.length()));
        // In this scenario, I fix all the necessaries digits types of the exercise.

        for(int i=4; i < length; i++){
            vector[i] = special.charAt(random.nextInt(special.length()));
        }
        StringBuilder result = new StringBuilder(); // If I just made a concatenation of Strings without a StringBuilder, the program will create a new objet in every loop
        for(int i = 0; i<vector.length; i++){
            result.append(vector[i]);
        }

        return result.toString();
    }

}

