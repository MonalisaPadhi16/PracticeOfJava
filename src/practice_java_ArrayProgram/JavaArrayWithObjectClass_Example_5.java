package practice_java_ArrayProgram;

//Single dimensional array:-

public class JavaArrayWithObjectClass_Example_5 {

	public static void main(String[] args) {
		
		Object a[] = new Object [6];
		
		a[0]=70;         //integer
		a[1]=25.5;       //double
		a[2]="Monalisa"; //String
		a[3]='L';        //char
		a[4]= true;      //boolean
		a[5]= 12345.6f;  //float
		//a[6]= "Litu";
		
		for(Object f:a)
		{
			System.out.println(f);
		}
		
		//To store multiple datatypes data in a single element
		System.out.println("***************************************************************");
        System.out.println("Another example to store multiple datatypes in a single element");	
        System.out.println("-----------------------------------------------------------------");
        
		Object v[]= {101,'d',"Litu",123.90f,true,20.1};
		
		for(Object o:v)
		{
			System.out.println(o);
		}
		
		
		
		 System.out.println("Another Example of multiple element using Object class");
		 System.out.println("********************************************************");
		 
		 
		Object M[]= {50,"abcd",105.7f,true,'M',111,"Monday",202,100,"Monalisa"};
		
		for(Object p:M)
		{
			System.out.println(p);
		}
	}

	
}

