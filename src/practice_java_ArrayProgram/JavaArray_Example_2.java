package practice_java_ArrayProgram;

// How to read elements from an array and how to know the length of an array?
// String s[] = new String[5];---->String Values array

public class JavaArray_Example_2 {

	public static void main(String[] args) {


		String s[] = new String[5];
		
		s[0]="Welcome to Happy World";
		s[1]="Welcome to My Family";
		s[2]="Happy Vacation";
		s[3]= "Happy Life";
		s[4]= "Welcome Back";
		
		System.out.println(s.length);//returns length of an array
		
		for(String i :s)
		{
			System.out.println(i);
		}
	}
}
