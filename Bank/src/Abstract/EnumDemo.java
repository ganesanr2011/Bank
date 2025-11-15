package Abstract;
enum level{
	BEGINNER("B"),INTERMEDIATE("I"),ADVANCED("A");// Constant values
	private String abbre;
	level(String ab)
	{
		abbre=ab;
	}
	String getAbbr(){
		return abbre;
	}
}
public class EnumDemo {

	public static void main(String[] args) {
		level l1=level.ADVANCED;
		System.out.println(l1);
System.out.println(l1.getAbbr());
System.out.println(l1.toString());
System.out.println(l1.ordinal());
	}

}
