package practice_java_ControlStatement;

public class Swapping_MethodProgram {

	public static void main(String[] args) {
		
		
		int a =10;
		int b =20;
		
		System.out.println("Value of a is before swapping :"+ a);
		System.out.println("Value of b is before swapping :"+ b);
		
		int c;
		
		c=a;
		a=b;
		b=c;
		
		System.out.println("Value of a is after swapping :"+ a);
		System.out.println("Value of b is after swapping :"+ b);
	}

}
