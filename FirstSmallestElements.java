//prgm for first Smallest elements from unsorted Array
import java.util.Arrays;
class FirstSmallestElements{
	public static void main(String[] args) {
		int[]arr=new int [10];
		for (int i=0;i<arr.length ; i++) {
			arr[i]=(int)(Math.random()*100);
		}
        System.out.println("Before : "+Arrays.toString(arr));
        int min=Integer.MAX_VALUE;
       for(int ele:arr){
            if(ele<min)
            	min=ele;
       }
       System.out.println("Smallest Elements :"+min);
	}
}