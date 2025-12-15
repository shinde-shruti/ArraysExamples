//prgm for find the second smallest of unsorted array
import java.util.Arrays;
class SecondSmallestEle{
	public static void main(String[] args) {
		int[]arr=new int [20];
		for (int i=0;i<arr.length ; i++) {
			arr[i]=(int)(Math.random()*100);
		}
		System.out.println(Arrays.toString(arr));

		int min1=Integer.MAX_VALUE;
		int min2=Integer.MAX_VALUE;
		for(int ele : arr){
			if(ele<min1){
			min2=min1;
			min1=ele;
		}
		}
		System.out.println("Second smallest : "+min2);
       
	}
}