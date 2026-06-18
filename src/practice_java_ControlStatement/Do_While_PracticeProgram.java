package practice_java_ControlStatement;
/*initialization;
do
{ statements; ---->In do while loop, first time it will not check the condition and
enter into the loop and then statements will execute...but 2nd time it will check the condition.
updations;--->here though the condition is false, but it will print 1st time it will enter 
into the condition, it will print and then it will check the condition
}*/


public class Do_While_PracticeProgram {

	public static void main(String[] args) {
		
		int i =1;
		
		//do {
		//	System.out.println("Good Morning:)");
		//	i++;
		//}
		//while(i<=5);
		
		
		do {
			System.out.println(i);
			i +=2; //i=i+2
		}while(i<=15);
	}
	
	
	
	}


