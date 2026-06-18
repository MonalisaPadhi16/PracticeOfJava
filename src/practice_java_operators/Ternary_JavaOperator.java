package practice_java_operators;

public class Ternary_JavaOperator {

	//Ternary Operator
	public static void main(String[] args) {
		//variable declaration
		
		int n1 = 10, n2 =20, maxNum;
		
		System.out.println("First number: " +n1);
		System.out.println("Second number: " +n2);
		
		//largest number among two
		maxNum = (n1>n2) ? n1 : n2;
		

		//Print the largest number
		
		 System.out.println("Maximum is = " + maxNum);
		
		System.out.println("**************************");
		System.out.println("**************************");
		System.out.println("**************************");
		
		int num1 =5, num2 =10,res;
		
		System.out.println("First Number: " +num1);
		System.out.println("Second Number:" +num2);
		
		//performing ternary operation
		res = (num1>num2) ? (num1 + num2):(num1 - num2);
		
		System.out.println("Result =" +res);
		
		
		

	}

}
