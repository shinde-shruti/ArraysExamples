//prgm for first largest elements from unsorted Array
import java.util.Arrays;
class FirstLargestElements{

	
	public static void main(String[] args) {
		int[]arr=new int [10];
		for (int i=0;i<arr.length ; i++) {
			arr[i]=(int)(Math.random()*100);
		}
        System.out.println("Before : "+Arrays.toString(arr));
        int max=Integer.MIN_VALUE;
       for(int ele:arr){
            if(ele>max)
            	max=ele;
       }
       System.out.println("Largest Elements :"+max);
	}
}