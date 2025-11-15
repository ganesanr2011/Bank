package Abstract;
class parent{
	void display() {
		System.out.println("Hello ja");
	}
}
class child{
	void display() {
		System.out.println("Hello java");
	}
}
class gchild extends child{
	
	}


public class multiple {


	public static void main(String[] args) {
		gchild m=new gchild();
m.display();
	}

}
