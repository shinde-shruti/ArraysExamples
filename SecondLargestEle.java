//prgm for find the second largest of unsorted array
import java.util.Arrays;
class SecondLargestEle{
	public static void main(String[] args) {
		int[]arr=new int [20];
		for (int i=0;i<arr.length ; i++) {
			arr[i]=(int)(Math.random()*100);
		}
		System.out.println(Arrays.toString(arr));//5,6,3,7,6,5

		int max1=Integer.MIN_VALUE;
		int max2=Integer.MIN_VALUE;
		for(int ele : arr){
			if(ele>max1){
			max2=max1;
			max1=ele;
		}
		}
		System.out.println(max2);//5,6,3,7,6,5
       
	}
}