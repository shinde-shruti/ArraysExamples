//prgm for find the second smallest element from an array
import java.util.Arrays;
class SecondSmallestElementSorted{
	public static void main(String[] args) {
		int[]arr=new int [20];
		for (int i=0;i<arr.length ; i++) {
			arr[i]=(int)(Math.random()*100);
		}

		Arrays.sort(arr);
		System.out.println(
			Arrays.toString(arr));
         
		int min=smallest(arr);
		System.out.println("second Smallest : "+min);
	}
	public static int smallest(int []arr){
		int min1=arr[0];
		for (int i=1;i<arr.length ;i++ ) {
			   if(arr[i]!=min1)
                    return arr[i];
              }   
              return min1; 
		}
	  
}