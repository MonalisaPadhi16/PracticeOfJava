package practice_java_ControlStatement;

public class LargestOfAllNumbers {

	public static void main(String[] args) {
		
		    int a = 70;
	        int b = 100;
	        int c = 55;

	        if ((a > b) && (a > c)) {
	            System.out.println("a is the largest number");
	        } else if ((b > a) && (b > c)) {
	            System.out.println("b is the largest number");
	        } else {
	            System.out.println("c is the largest number");
	        }

	    }

	}