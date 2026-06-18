package practice_java_ArrayProgram;

// how to store values without limit example:-

public class JavaArray_Example_3 {

	public static void main(String[] args) {
		
		//int i[] = new int[10];
		
		int a[]= {100,200,300,400,500,600}; // we can store any number of elements
		
		int sum =0;
		
		for(int i:a) 
		{
			System.out.println(i);
			sum=sum+i;
		}
            System.out.println(sum);
	}

}
