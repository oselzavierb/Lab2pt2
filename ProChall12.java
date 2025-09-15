import java.util.Scanner;
/**
 * Creating a program that asks the user to enter the name of his or
 * her favorite city using a scanner object.
 * @author Osel Belgica, oselzavierb@gmail.com
 * @since 9/13/2025
 * @version v1.0
 */
public class ProChall12
{
    public static void main(String[] args) {
        // Create Scanner Object
        
        Scanner keyboard = new Scanner(System.in);
        
        // Input
        
        System.out.print("Name of favorite city: ");
        String city = keyboard.nextLine();
        
        // Display
        
        System.out.println("Number of characters: " + city.length());
        System.out.println("In Uppercase: " + city.toUpperCase());
        System.out.println("In Lowercase: " + city.toLowerCase());
        System.out.println("First character: " + city.charAt(0));
    }
}