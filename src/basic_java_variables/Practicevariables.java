package basic_java_variables;

public class Practicevariables {

	public static void main(String[] args) {
        
		String name ="Monalisa";
		System.out.println("My Name is " + name);
		
		String firstname = " Monalisa ";
		String lastname = " Padhi ";
		String fullname = firstname  +  lastname;
		System.out.println(fullname);
		
		int i =10;
		int k =5;
		System.out.println(i + k);
		
	//To declare more than one variable of the same type, you can use a comma-separated list:
		
		int x =5, y=6, z=10;
		System.out.println(x + y + z);
		
   // You can also assign the same value to multiple variables in one line:---One Value to Multiple Variables

		int a,b,c;
		a = b = c =50;
		System.out.println(a + b + c);
		
	}

}
