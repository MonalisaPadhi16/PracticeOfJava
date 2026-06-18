package practice_java_ControlStatement;
//Usages:- Break command will come out from the loop based on certain condition
public class Break_Statement {

	public static void main(String[] args) {
		
		for(int i=1; i<=10;i++) {
			
			if(i==5) {
				break;
			}
			System.out.println(i);
		}

	}

}
