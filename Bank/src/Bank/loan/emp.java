package Bank.loan;

public class emp {

	public static void main(String[] args) {
    emp employee1= new emp();
    employee1.deposit(115,364597); // method calling statement 2 argument/ parameters
    int money=employee1.withdraw(1000,364597);
    System.out.println("Withdrawn  " + money);
    employee1.enquiry(); //same method name with diff no of arguments or data type in same class
    employee1.enquiry(364596);// method overloading
    employee1.enquiry(14.24f);
	}
	private void enquiry(float gold) {
    System.out.println("Gold rate please "+ gold);
		
	}
	private void enquiry(int acc) {
    System.out.println(acc);
		
	}

	private void enquiry() {
		System.out.println("General enquiry");
		
	}

	private int withdraw(int amt, int acc) 
	{
		return 100;
				
	}

	private void deposit(int amt, int acc) // method signature 
	{
		// method body/ definition
	System.out.print("Cash deposited $ "+amt);
	System.out.println(" to the account#  "+acc);
		
	}

}
