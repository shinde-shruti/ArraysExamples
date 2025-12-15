//prgm for find the first largest elemnts for sorted array
import java.util.Arrays;
class FirstLargestElementsSorted{
	public static void main(String[] args) {
		int[]arr=new int [10];
		for (int i=0;i<arr.length ; i++) {
			arr[i]=(int)(Math.random()*100);
		}
        System.out.println("Before : "+Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println("Sorted Array : "+Arrays.toString(arr));
        
        	int max=arr[arr.length-1];
        System.out.println("First largest element : "+max);
        
	}
}