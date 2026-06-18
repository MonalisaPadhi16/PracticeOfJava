package practice_java_ControlStatement;
/*for_loop
 for(initialization;conditions,updation-->inc/dec)
{ 
statements;
}*/

public class ProgWithLoopStatement {

	public static void main(String[] args) {
	
	//WAP to print GoodMorning 5 times using For-loop
		
		for(int i=1 ;i<=10; i++) {
			System.out.println("Good Morning");
		}
		
		System.out.println("**********************************");
		
		{
			for (int j=1; j<=50; j++) {
				System.out.println(j);
			}
		}
		
		System.out.println("**********************************");
		//WAP to print even numbers between 1to20
		
		{
			for (int k =1; k<=20;k++) {
				if (k%2==0) {
					System.out.println(k);
				}
			
		
			System.out.println("**********************************");
			
			
		//WAP to find Odd number between 1 to 50
			
			for (int j=1;j<=10;j++) {
				if (j%2!=0) {
					System.out.println(j);
				}
			}
			
			}
			
			//WAP to print alphabets from A to Z in a straight line
			
			for (char ch='A'; ch<= 'Z';ch++) {
				System.out.print(ch + "");
			}
		}
	}

}
