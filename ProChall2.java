import java.util.Scanner;
/**
 * Creating a program that displays my first, middle, and last name including my initials.
 *
 * @author Osel Belgica, oselzavierb@gmail.com
 * @since 9/12/2025
 * @version v1.1
 */
public class ProChall2
{
    public static void main (String[] args) {
        // Create Scanner Object
        Scanner keyboard = new Scanner(System.in);
        
        // User input
        System.out.print("First Name: ");
        String firstName = keyboard.nextLine();

        System.out.print("Middle Name: ");
        String middleName = keyboard.nextLine();
        
        System.out.print("Last Name: ");
        String lastName = keyboard.nextLine();
        
        //Declaring char Variables
        char firstInitial = firstName.charAt(0);
        char middleInitial = middleName.charAt(0);
        char lastInitial = lastName.charAt(0);
        
        //RESULTS
        System.out.println("Full Name: " + firstName + " " + middleName + " " + lastName);
        System.out.println("Initials: " + firstInitial + middleInitial + lastInitial);
    }
    }