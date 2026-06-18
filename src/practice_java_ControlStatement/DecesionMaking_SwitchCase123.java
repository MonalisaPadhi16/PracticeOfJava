package practice_java_ControlStatement;

public class DecesionMaking_SwitchCase123 {

	public static void main(String[] args) {
		byte b =3;
		switch(b) {
		
		case 1:{
			System.out.println("Successfully Ordered Phone");
		}
		break;
		case 2:{
			System.out.println("Successfully Ordered Laptop");
		}
		break;
		case 3:{
			System.out.println("Successfully Ordered Airpod");
		}
		break;
		case 4:{
			System.out.println("Successfully Ordered Food");
		}
		break;
		case 5:{
			System.out.println("Successfully Ordered Beverage from Amazon");
		}
		break;
		case 6:{
			System.out.println("Successfully Ordered household Items");
		}
		break;
		default:
		{
			System.out.println("This is the invalid inputs");
		}
		
		}
	}

}