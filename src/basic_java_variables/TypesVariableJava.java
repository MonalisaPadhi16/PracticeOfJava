package basic_java_variables;
//types of variables in Java(Static,local & instance)
public class TypesVariableJava {
	
	static int a =25;// static variable
	
	public void test() {
		int i = 50;// local variable
		String s ="Hello Everyone";
		
		System.out.println(i);
		System.out.println(s);
	}
	public static void main(String[] args) 
	{
		int ab=75;// instance variable
		System.out.println(a);
		System.out.println(ab);
		
		
		TypesVariableJava tvj =new TypesVariableJava();
		tvj.test();
		
		
		
		

	}

}
