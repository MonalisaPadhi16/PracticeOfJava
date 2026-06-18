package practice_jav_String;

public class PracticeString_class {

	public static void main(String[] args) {
	// String	
		
		String greeting = "Hello Afternoon";
		System.out.println(greeting);
		
		
	//String length
		
		String text = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		System.out.println("The length of the text string is "  +  text.length());
		
		
	// String with UpperCase and Lower Case
		
		 String txt = "Hello Monalisa";
		    System.out.println(txt);
		    System.out.println(txt.toUpperCase());
		    System.out.println(txt.toLowerCase());
		    
     // The indexOf() method returns the index (the position) of the first occurrence 
     //of a specified text in a string
		    
		    String xt = "My Name is Monalisa";
		    System.out.println(xt.indexOf("Monalisa"));
		    
		 //String Concatenation  
		    
		    String firstName = "Monalisa";
		    String lastName = "Padhi";
		    System.out.println(firstName + " " + lastName);
		    
		    String firstName1 = "Litu";
		    String lastName1 = "Lisa";
		    System.out.println(firstName1.concat(lastName1));
		    
		    String state = "Karnataka";
		    String capital ="Bangalore";
		    System.out.println(state + " " + capital);
		    
		    String country = "India";
		    String city = "Bhubaneswar";
		    System.out.println(country.concat(city));
		    
		//Java uses the + operator for both addition and concatenation.
		    
		    int x = 10;
		    int y = 20;
		    System.out.println(x+y);
		    
		    //Java uses the + operator for both addition and concatenation.
		    
		    int i = 10;
		    String s = "20";
		    System.out.println(i+s);
		 //If you add two strings, the result will be a string concatenation:   
		    String r = "20";
		    String t = "23";
		    System.out.println(r+t);
		    
		 //Because strings must be written within quotes, Java will misunderstand this string, and generate an error:
		 //String txt = "We are the so-called "Northern People of India" from the north.";
		    
		    String textSent = "We are the so-called \"Lions\"from our State.";
		    System.out.println(textSent);
	}
}
