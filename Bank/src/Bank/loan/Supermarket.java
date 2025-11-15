package Bank.loan;

public class Supermarket {
    String proname;
    int price, discount;
	 public Supermarket(String proname,int price,int discount)// consructor initialize object specific values
    {                      //constructor with class name auto call when object created,no return datatype
    	this.proname=proname;
    	this.price=price;
    	this.discount=discount;
		 System.out.println("Hi" + proname+price+discount);
    }
	 public Supermarket(String proname,int price) // constructor overloading
	    {                      
	    	this.proname=proname;
	    	this.price=price;
	    }
	    
	public static void main(String[] args) 
		{
	Supermarket prod1=new Supermarket("Soap",20,3);
//	prod1.proname="Soap";
//	prod1.price=20;
//	prod1.discount=3;
	Supermarket prod2=new Supermarket("Shampoo",10,2);
//	prod2.proname="Shampoo";
//	prod2.price=10;
//	prod2.discount=2;
	Supermarket prod3=new Supermarket("biscuit", 15,1);
	Supermarket prod4=new Supermarket("Rice",15);
//	prod3.proname="biscuit";
//	prod3.price=15;
//	prod3.discount=3;
	prod1.sell();
	prod2.sell();
	prod3.sell();
	prod1.giveback();
	prod4.sell();
	
	}
	private void giveback()
	{
		System.out.println(proname);
		System.out.println(price);
		System.out.println(discount);
			
	}
	private void sell() 
	{
	System.out.println(proname);
	System.out.println(price);
	System.out.println(discount);
		
	}

}
