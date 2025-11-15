package Abstract;
class outer1
{
	int num=0;
		void display() 
		{
		System.out.println("Outer display");

}
class inner
{
			int i=0;
			void display() {
				System.out.println("Inner display");
			}
		}}
public class outer {
		
	public static void main(String[] args) {
	outer1 o=new outer1();
	o.num=10;
	o.display();
outer1.inner i1 =o.new inner();
i1.i=100;
i1.display();
	}

}
