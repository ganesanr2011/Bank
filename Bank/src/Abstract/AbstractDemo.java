package Abstract;
abstract class member{
	private String name;
	abstract void welcomeMessage();
}
class student extends member{
	void welcomeMessage() {
		System.out.println("Welcome Student");
	}
}
class teacher extends member{
	void welcomeMessage() {
		System.out.println("Welcome Teacher");
	}
	final double PI=3.14;// we can't override final variable and method
}// we can give class also under final so we can't inherit that class
public class AbstractDemo {

	public static void main(String[] args) {
	teacher t1=new teacher();
	t1.welcomeMessage();
    student s1=new student();
    s1.welcomeMessage();
    member m=new teacher();
    member[] m1=new member[4];
    m1[0]=new student();
    m1[1]=new teacher();
    m1[2]=new student();
    m1[3]=new teacher();
    for(member m2:m1) {
    	m2.welcomeMessage();
    	String a="java";
    	String b="Java";
    	String a1=new String("java");
    	String a2=new String("Java");
System.out.println((a==b)+" "+(a1==a2));  // object comparison not data
System.out.println(a1.equals(a2));// data comparison

    }
	}

}
