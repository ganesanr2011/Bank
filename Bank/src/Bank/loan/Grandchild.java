package Bank.loan;

public class Grandchild extends Child2{

	public static void main(String[] args) 
	{
	Grandchild gc=new Grandchild();
	System.out.println(gc.amount);
	gc.takebike();
	gc.play();
	gc.study();
    gc.education();
	}
void education()
{
System.out.println("Medicine");	
}

	private void study() 
	{
	System.out.println("Studyng");
		
	}

}
