//prgm for the binary search algorithm by iterative approch
import java.util.Arrays;
class BinarySearchIterative{
	public static void main(String[] args) {
		int []arr=new int [20];
		for (int i=1;i<arr.length;i++ ) arr[i-1]=i;
		Arrays.sort(arr);
			System.out.println(Arrays.toString(arr));
			int key=78;
			int pos=binarySearch(arr,arr.length,key);
			System.out.println(key+" :"+pos);
         }

          public static int binarySearch(int arr [],int n,int key){
		   int min=0; int max=n-1;
		   while(min<=max){
		   	int mid=(max+min)/2;
		   	if(arr[mid]==key) return mid;
		   	else if(key<arr[mid]) max=mid-1;
		   	else min=mid+1;
		   }
		   return -1;
	}
}