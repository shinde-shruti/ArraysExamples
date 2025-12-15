//initialize an Array using the user input.
import java.util.Scanner;
import java.util.Arrays;
class UserInput{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the size of an array :");
		int size=sc.nextInt();
		int []arr=new int[size];
		System.out.println("Before initilize :"+Arrays.toString(arr));
		for (int i=0;i<size ;i++ ) {
			System.out.print("Enter "+(i+1)+" ele :");
			arr[i]=sc.nextInt();
		}
		System.out.println("After initilize :"+Arrays.toString(arr));

	}
}