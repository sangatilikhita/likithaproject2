package project2;
import java.util.Scanner;
public class loanmangement {

	
		public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of loans: ");
	        int n = sc.nextInt();

	        loan[] loans = new loan[n];

	        for (int i = 0; i < n; i++) {
	            System.out.println("Enter details for Loan " +(i+1)+ ":");
	            System.out.println("Loan ID: ");
	            String id = sc.next();
	            System.out.println("Borrower Name: ");
	            String name = sc.next();
	            System.out.println("Principal: ");
	            double principal = sc.nextDouble();
	            System.out.println("Interest Rate: ");
	            double rate = sc.nextDouble();
	            System.out.println("Years: ");
	            int years = sc.nextInt();

	            loans[i] = new loan(id, name, principal, rate, years);
	        }
	        System.out.println("--- All Loans ---");
	        for (int i = 0; i < loans.length; i++) 
	        {
	            loans[i].display();
	        }
	        
	        
	        System.out.println("\n--- Loan Comparisons ---");
	        for (int i = 0; i < n - 1; i++) {
	            System.out.println(loans[i].compareLoan(loans[i + 1]));
	        }
	        
	        
	        loans[0].findMaximumPrincipal(loans);
	        
		}

	}

