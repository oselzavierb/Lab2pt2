import java.util.Scanner;
/**
* Create a program that calculates:
* The amount paid for the stock alone
* The amount of the commission
* The total amount paid
*
* @author Osel Belgica, oselzavierb@gmail.com
* @version v1.0
* @since 9/14/2025
*/
public class ProChall15
{
    public static void main (String[] args){
////variables
//double vars for pricePerShare, totalCostShares, commission, total
        double pricePerShare, totalCostShares, commission, total;
//create a constant (final double) for COMM_RATE set to 2%
        final double COMM_RATE = 0.02;
////get input for number of shares and cost per share using a Scanner object
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Number of shares: ");
        int numberOfShares = keyboard.nextInt();
        System.out.print("Price per share: ");
        pricePerShare = keyboard.nextDouble();
////computations
//assign totalCostShares with product of what and what?
        totalCostShares = numberOfShares * pricePerShare;
        
//assign commission with product of what (hint step above) and what?
        commission = totalCostShares * COMM_RATE;
//assign total with addition of what and what (hint look at above two values)
        total = totalCostShares + commission;
////display output
System.out.printf("Total cost of shares are: $%,.2f\n", totalCostShares);
System.out.printf("Commission cost is: $%,.2f\n", commission);
System.out.printf("Total cost is: $%,.2f\n", total);
}//// end main()
}//// end class
