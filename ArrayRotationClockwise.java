//prgm for ratation of an array in cliock wise direction
import java.util.*;
class ArrayRotationClockwise{
	public static void main(String[] args) {
		int []arr=new int[10];
		for (int i=0;i<arr.length ;i++ ) arr[i]=i+1;
		System.out.println("Before Rotation : "+Arrays.toString(arr));
		int rotation=new Scanner(System.in).nextInt();
		for (int i=0;i<rotation ;i++ ) {
			  int temp=arr[0];
			  for (int j=1;j<arr.length ;j++ ) {
			  	    arr[j-1]=arr[j];
			  }
			  arr[arr.length-1]=temp;
		}
		System.out.println("After Rotation : "+Arrays.toString(arr));

	}
}