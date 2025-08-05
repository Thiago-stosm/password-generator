import java.util.InputMismatchException;
import java.util.Scanner;
import java.security.SecureRandom;

public class Main {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.print("ENTER DE LENGTH OF THE PASSWORD: ");
        int x;
        while(true){
            try{
                x = sc.nextInt();
                break;
            }catch (InputMismatchException e){
                System.out.println("ENTER A VALID DIGIT...");
                sc.nextLine();
            }
        }

        PasswordGenerator passwordGenerator = new PasswordGenerator();
        String password = passwordGenerator.generatePassword(x);
        System.out.printf("PASSWORD: %s", password);
    }
}

