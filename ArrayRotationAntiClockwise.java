//prgm for ratation of an array in Anticlock wise direction
import java.util.*;
class ArrayRotationAntiClockwise{
	public static void main(String[] args) {
		int []arr=new int[10];
		for (int i=0;i<arr.length ;i++ ) arr[i]=i+1;
		System.out.println("Before Rotation : "+Arrays.toString(arr));
		antiClockwiseRotation(arr,new Scanner(System.in).nextInt());
		System.out.println("After Rotation : "+Arrays.toString(arr));
       }
		public static void antiClockwiseRotation(int []arr,int rotation){
		for (int i=0;i<rotation ;i++ ) {
			  int temp=arr[arr.length-1];
			  for (int j=arr.length-2;j>=0 ;j-- ) {
			  	    arr[j+1]=arr[j];
			  }
			  arr[0]=temp;
		   }
		}
		
}