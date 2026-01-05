//prgm for searching an using recursive approach o(n) complexcity
import java.util.Arrays;

class LinearSearchRecursive{
	public static void main(String[] args) {
		int []arr=new int [20];
		for (int i=0;i<arr.length;i++ ) {
			arr[i]=(int)(Math.random()*100);
		}
			System.out.println(Arrays.toString(arr));
			int key=10;
			int pos=linearSearchRecursive(arr,arr.length,key,0);
			System.out.println(key+" :"+pos);

		
	}
	public static int linearSearchRecursive(int arr [],int n,int key,int i){
		if(i==n) return -1;
		if(arr[i]==key) return i;
		return linearSearchRecursive(arr,n,key,++i);
	}
}