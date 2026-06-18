package practice_java_ArrayProgram;

public class JavaArray_Example_4 {

	public static void main(String[] args) {


		
		  char c[] = new char[3];
		  c[0]='a';
		  c[1]='b';
		  c[2]='c';
		  
		  for(char s:c)
		  {
			 System.out.println(s); 
		  }
		  System.out.println("char index length is:-" + c.length );
	}

}
