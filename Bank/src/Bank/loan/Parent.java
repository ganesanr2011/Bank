package Bank.loan;

public class Parent
{
    protected int amount =1000;
	public static void main(String[] args) 
		{
Parent pp=new Parent();
pp.takebike();
pp.education();
	}
void education() 
{
System.out.println("Engineering");
		
	}
protected void takebike()
{
	System.out.println("Bike riding");
	System.out.println(amount);
}

}
