package Abstract;
interface vehicle{
	void ride();
}
class car implements vehicle{
	public void ride(){System.out.println("You are riding a car");}
}
class bike implements vehicle{
	public void ride() {System.out.println("You are riding a bike");}
}
class mechanic{
	void check(vehicle v) {
		System.out.println("Checking");
		v.ride();
		}
}
public class Interface {

	public static void main(String[] args) {
		mechanic m=new mechanic();
		car c=new car();
		bike b=new bike();
		m.check(c);
		m.check(b);

	}

}
