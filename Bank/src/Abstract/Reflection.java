package Abstract;
import java.lang.reflect.*;
public class Reflection {
	public static void main(String[] args) {
		teacher t2=new teacher();
	Class cls =t2.getClass();
	System.out.println(cls.getName());
Method[] met=cls.getMethods();
for(Method m:met)
{
	System.out.println(m.getName());
	}
	}

}