package agbo.prelim;

import java.util.Scanner;


public class AGBOPrelim {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter price of item: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        
        double total = price * quantity;

        
        System.out.println("Total amount: " + total);

        sc.close();
    }
}
    
    

