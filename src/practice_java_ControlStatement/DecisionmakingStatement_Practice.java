package practice_java_ControlStatement;

// if & if-else & else-if & else
public class DecisionmakingStatement_Practice {

	public static void main(String[] args) {
		
		int x =25;
		int y = 35;
		if (x > y) {
			System.out.println("The statement is true");
		}                                                //if & else statement
		else {
			System.out.println("The Statement is false");
		}
	
		System.out.println("*****************************************");
		
		// if & else-if & else statement
		
		int age = 30;
		if (age < 25) {
			System.out.println("Good Morning");
		}
		else if (age > 15){
			System.out.println("Good Day");
			
		}
		else {
			System.out.println("Good Evening");
		}
		
	     System.out.println("*****************************************");	
		/*Syntax of if-else-if statement is given below.

               if(condition 1) {    
               statement 1; //executes when condition 1 is true   
               }  
               else if(condition 2) {  
               statement 2; //executes when condition 2 is true   
               }  
               else {  
               statement 2; //executes when all the conditions are false   
               }  */
		
		// if-else-if statement
		
		String address = "Banglore,India";
	//  String address = "Delhi,India";
		
		if (address.endsWith("India")) {
		    if (address.contains("Banglore")) {
		        System.out.println("Your City is Bangalore");
		    } else if (address.contains("Delhi")) {
		        System.out.println("Your City is Delhi");
		    } else {
		        System.out.println(address.split(",")[0]);
		    }
		} else {
		    System.out.println("You are not living in India");
		}
		
		
		System.out.println("*****************************************");
		//Nested if-statement
		
		/*
		 * if(condition 1) {    
           statement 1; //executes when condition 1 is true   
           if(condition 2) {  
           statement 2; //executes when condition 2 is true   
           }  
           else{  
           statement 2; //executes when condition 2 is false   
           }  
           }  
		 */
		
		   String address1 = "Delhi, India";
		   //String address1 = "Meerut, India";
		   //String address1 = "Greater Noida, India";
		   
		   if(address1.endsWith("India")) {
		   if (address1.contains("Meerut"))
		   {
			   System.out.println("Your City is Meerut");
		   }
		   else if (address1.contains("Greater Noida"))
		   {
			   System.out.println("Your City is Greater Noida");
		   }
		   else 
		   {
			   System.out.println(address1.split(",")[0]);
		   }
		   }else{
			   System.out.println("You are not living in India");
		   {
			   
		   }
		   }
		   
		}
}
