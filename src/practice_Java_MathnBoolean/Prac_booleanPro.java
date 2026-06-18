package practice_Java_MathnBoolean;

//boolean program_java

public class Prac_booleanPro {

	public static void main(String[] args) {
		
		boolean toughJava = true;
		boolean isJavaFun = false;
		System.out.println(toughJava);
		System.out.println(isJavaFun);
		
		System.out.println("********************");
		
		int x =15;
		int y =10;
		System.out.println(x>y);
		System.out.println(x<y);
		
		System.out.println("**********************");
		
		System.out.println(x==15);
		System.out.println(x!=15);
		
		System.out.println("**********************");
		
		int myAge = 25;
	  //int myAge = 16;
		int votingAge = 18;
		System.out.println(myAge >= votingAge);
		
		if (myAge >= votingAge) {
			System.out.println("Eligible to Vote");
		}	
		else 
		{
			System.out.println("Not Eligible to vote");
		}
		}
	}


