package practice_java_exceptionHandling;

public class ThrowsProgram {

	
	void div() {
	  System.out.println(10/0);
	}
	public static void main(String[] args) throws Exception {
		
		ThrowsProgram tp = new ThrowsProgram();
		tp.div();

		
	}

}
