package practice_java_ArrayProgram;
//two dimensional array without limit
public class TwoDimensionalArray {

	public static void main(String[] args) {
		
		int a[][]= {{10,20,30},{40,50,60},{70,80,90},{25,35,45},{55,65,75}};
		
		for(int i[]:a)
		{
			for(int j:i)
			{
				System.out.print(j+ " ");
			}
			
			System.out.println();
		}

	}

}
