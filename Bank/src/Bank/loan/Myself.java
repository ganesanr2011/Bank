package Bank.loan;

public class Myself {
	 private int atm_pin=1234; // private modifier
     int pass=5678; // default modifier
    
	public static void main(String[] args) 
	{
              Myself ms=new Myself();
              System.out.println(ms.atm_pin);
              System.out.println(ms.pass);
              ms.setpin();              
	}
 void setpin() // default
{
	System.out.println("new pin");
}
}
