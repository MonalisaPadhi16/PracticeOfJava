package basic_java_variables;
// if we use final for any variable ,then that is the final variable's value is final only
// we can't change the variable's value or re-assign that value
public class JavaVariablewithFinal {

	public static void main(String[] args) {
		
		int myNum =20;
		final int myNum1 =30;
		//myNum1=40;
		System.out.println(myNum1);
		
		final int myNum2=50;
		//myNum2=55;
		System.out.println(myNum2);
		
		int myNum3=65;
		myNum3=70;
		System.out.println(myNum3);
		
		int myNumber;
		myNumber =100;
		System.out.println(myNumber);
	}

}
