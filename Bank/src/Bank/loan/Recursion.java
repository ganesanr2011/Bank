package Bank.loan;
public class Recursion {
	static int fact(int n)
	{
		if(n==0)
			return 1;
		return n*fact(n-1);
		}
	static void fibonacci(int N)
	{
		int n1=20,n2=10,n3=0;
		for (int i=0;i<=N;i++)
		{
			System.out.print(n1+" ");
		n3= n1+n2;
		n1=n2;
		n2=n3;
		
	}
		
		}

	public static void main(String[] args) {
		int n=10;
		System.out.println(fact(n));
fibonacci(n);
	}

}
