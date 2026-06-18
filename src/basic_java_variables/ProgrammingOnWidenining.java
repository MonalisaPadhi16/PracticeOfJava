package basic_java_variables;
//Java Variable Example: Widening

public class ProgrammingOnWidenining {

	public static void main(String[] args) {
		int a =55435;
		double d =a; //Automatic casting: int to double
		
		int i = 68;
		float fl =i;  // Automatic casting: int to float
		
		System.out.println(a);
		System.out.println(d);
		System.out.println(i);
		System.out.println(fl);

//Java Variable Example: Narrowing (Typecasting)
		
		float f1= 25.5f;
		// int b = f1;//CTE
		int b = (int)f1;  // Manual casting: float to int
		
		float f2 =75.5f;
		int x = (int)f2;
		System.out.println(f1);
		System.out.println(b);
		System.out.println(f2);
		System.out.println(x);
	}

}
