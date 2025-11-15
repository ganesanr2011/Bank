package Abstract;

public class Wrapper {

	public static void main(String[] args) {
int i=10;
float f;
Integer i1=Integer.valueOf(14);// Boxing wrapping
System.out.println(i1.intValue());//unboxing
Integer i2=4;// auto boxing
int k=i2;//autounboxing
System.out.println(i2.intValue());
String s="123";
int a= Integer.parseInt(s);
System.out.println(a);

	}

}
