package practice_java_Stringmethods_Operations;

public class StringMethodsOperationsPerform {

	public static void main(String[] args) {
		
	//finding the length	
		String s="Welcome";
		System.out.println(s.length()); //number of characters in the String
		
		//concatenation
		
		String s1="Welcome To ";
		String s2="India";
		
		System.out.println(s1+s2);
		
		//another way to concat the String
		
		System.out.println(s1.concat(s2));
		
		//another way to concat the String
		
		System.out.println("Welcome To The " + " World");
		
		//another way to concat the String
		
		System.out.println("Welcome To The ".concat(" World"));
		
		
		
	}

}
