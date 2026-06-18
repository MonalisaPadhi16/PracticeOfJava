package practice_java_exceptionHandling;

public class NestedExpection_trycatch {

	public static void main(String[] args) {
		int[]a= {10,20,30};
		try {
			System.out.println(10/0);
			try {
				System.out.println(a[10]);
			}
			catch(ArrayIndexOutOfBoundsException e) {
				System.out.println(e.getMessage());
			}
			
			//System.out.println(10/0);
		}
		catch(ArithmeticException e) {
			e.printStackTrace();
			System.out.println("Arithmethic");
		}

	}

}
