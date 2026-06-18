package practice_java_exceptionHandling;
//exception handling
public class Program_1 {

	public static void main(String[] args) {
		try {
			System.out.println(10/0);
			System.out.println();
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Hello");
			
		}
		catch(ArithmeticException e) {
			//System.out.println(e.getMessage());
			e.printStackTrace();
			System.out.println("Monalisa");
		}

	}

}
