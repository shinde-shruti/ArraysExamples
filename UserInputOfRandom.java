//prgm for user input by using random value
import java.util.Scanner;
import java.util.Arrays;
class UserInputOfRandom{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the size of an array :");
		int size=sc.nextInt();
		int []arr=new int[size];
		System.out.println("Before initilize :"+Arrays.toString(arr));
		for (int i=0;i<size ;i++ ) {
			arr[i]=(int)(Math.random()*10);
		}
		System.out.println("After initilize :"+Arrays.toString(arr));

	}
}