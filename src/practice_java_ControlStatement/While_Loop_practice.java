package practice_java_ControlStatement;

//initialization; 
//while(condition)
//{ statement; updation;}--->increment
//When the loop condition will exit, when the condition will be false.

//WAP to print numbers from 1 to 30 using while loop

public class While_Loop_practice {

	public static void main(String[] args) 
	{
        int i =1;
        while(i<=20) {
        System.out.println(i);// 1,2,3,4,5...20
        i++; // i= i+1
        	}
        
        System.out.println("Program Exited");
        System.out.println("***************************");
        
        
        
        int j =20;
        while(j<=25) {
        	System.out.println(j);//20,21,22....25
        	j++;//j=j+1
        }
     
        System.out.println("***************************");
        System.out.println("                           ");
        
     //even number displayed between 0-10   
        System.out.println("Even Numbers displayed between 0-10");
        
        int a =0;
        while (a<=10) {
        	System.out.println(a);
        	a+=2;
        }
        }
	
	
	}


