//prgm for find the second largest element from an  sorted array
import java.util.Arrays;
class SecondLargestElementSorted{
	public static void main(String[] args) {
		int[]arr=new int [20];
		for (int i=0;i<arr.length ; i++) {
			arr[i]=(int)(Math.random()*100);
		}

		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
         
		int max=largest(arr);
		System.out.println("second largest : "+max);
	}
	public static int largest(int []arr){
		int max1=arr[arr.length-1];
		for (int i=arr.length-2;i>=0 ;i-- ) {
			   if(arr[i]!=max1)
                    return arr[i];
              }   
              return max1; 
		}
	  
}