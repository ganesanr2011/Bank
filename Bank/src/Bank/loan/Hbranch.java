package Bank.loan;

public class Hbranch extends Hotel{

	public static void main(String[] args) 
	{
	
	Hbranch hb=new Hbranch();
	hb.supply();

	}

	@Override //Annotation
	void supply() 
	
	{
		System.out.println("Tea coffee Snacks");
		
	}

}
