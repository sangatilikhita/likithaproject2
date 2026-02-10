package project2;

public class loan {
	
		private String loanId;
		private String borrowerName;
		private double principal;
		private double interestRate;
		private int year;
		
		private static String bankName= "SLAY BANK";
		private static double baseInterestRate = 5.0;
		
		public static void displayBankWelcome() 
		{
	        System.out.println("WELCOME TO " + bankName);
	    }
		
		public loan()
		{
			this.loanId = "unknown";
			this.borrowerName = "unknown";
			this.principal = 0.0;
			this.interestRate = 0.0;
			this.year = 0;
		}
		public loan(String loanId, String borrowerName, double principal, double interestRate,int year)
		{
			this.loanId = loanId;
			this.borrowerName = borrowerName;
			this.principal = principal;
			this.interestRate = interestRate;
			this.year= year;
		}
		public double calculateTotalRepayment()
		{
			double interestAmount = principal*(interestRate/100)*year;
	        return principal + interestAmount;
		}
		public double calculateTotalRepayment(double extraCharges) {
	        return calculateTotalRepayment() + extraCharges;
	    }

	    public String compareLoan(loan other) {
	        if (this.principal > other.principal)
	            return this.loanId + " has larger principal than " + other.loanId;
	        else if (this.principal < other.principal)
	            return other.loanId + " has larger principal than " + this.loanId;
	        else
	            return "Both loans have equal principal";
	    }

	    public void display() {
	        System.out.println("Loan ID: " +loanId);
	        System.out.println("Borrower: " +borrowerName);
	        System.out.println("Principal: " +principal);
	        System.out.println("Interest Rate: " +interestRate+"%");
	        System.out.println("Years: " + year);
	        System.out.println("Total Repayment: " + calculateTotalRepayment());
	        System.out.println();
	    }
	    public void findMaximumPrincipal(loan[] loans) {
	        loan maxLoan = loans[0];
	        for (int i = 1; i < loans.length; i++) {
	            if (loans[i].principal > maxLoan.principal) {
	                maxLoan = loans[i];
	            }
	        }
	        System.out.println("Loan with the Maximum Principal:");
	        maxLoan.display();
	    }

	}
}
