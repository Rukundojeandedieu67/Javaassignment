package my.supermarket;
import java.util.Scanner;

public class supermarket {

	public static void main(String[] args) {
	Scanner sm=new Scanner(System.in);
		// asking items bought
System.out.println("Enter number of items bought: ");
int k=sm.nextInt();

//Arrays for storing details
String[] itemnames = new String[k];
double[] prices = new double[k];
int[] quantities = new int[k];
double[] subtotals = new double[k];

double grandtotal =0;

//for loop to process items:
for(int i =0; i<k; i++) {
	System.out.println("\nEnter details of item" +(i + 1));
	
	System.out.println("Item name: ");
	sm.nextLine();
	itemnames[i] = sm.nextLine();
	
	System.out.println("price per unit in RWF: ");
	prices[i] =sm.nextDouble();
	
	System.out.println("Quantity purchased in Kg: ");
	quantities[i] =sm.nextInt();
	
	//calculating subtotals
	subtotals[i] = prices[i] * quantities[i];
	grandtotal += subtotals[i];
	
	
}

//Discount calculation
double discount =0;
if (grandtotal > 50000) {
	discount = grandtotal * 0.05;
	}

double totalAmount = grandtotal - discount;

//Receipt 
System.out.println("\n========== SUPERMARKET RECEIPT ==========");
System.out.printf("%-15s %-10s %-15s %-10s\n", "Item", "Qty", "Price/unit", "Subtotal");

System.out.println("\n========== SUPERMARKET RECEIPT ==========");
System.out.printf("%-15s %-10s %-15s %-10s\n", "Item", "Qty", "Price/unit", "Subtotal");

System.out.println("-----------------------------------------");
System.out.printf("Grand Total: %.2f\n", grandtotal);
System.out.printf("Discount: %.2f\n", discount);
System.out.printf("Final Amount Payable: %.2f\n", totalAmount);
System.out.println("=========================================");



 

	}

}
