//prgm for the binary search algorithm by recursive approch
import java.util.Arrays;
class BinarySearchRecursive{
	public static void main(String[] args) {
		int []arr=new int [20];
		for (int i=0;i<arr.length;i++ ) {
			arr[i]=(int)(Math.random()*100);
		}
		Arrays.sort(arr);
			System.out.println(Arrays.toString(arr));
			int key=10;
			int pos=binarySearch(arr,0,arr.length-1,key);
			System.out.println(key+" :"+pos);
         }

          public static int binarySearch(int arr [],int min,int max,int key){
		   if(min>max) return -1;
		   int mid=(max+min)/2;

		   if(arr[mid]==key) return  mid;
		   else if(key<arr[mid]) return binarySearch(arr,min,mid-1,key);
		   else  return binarySearch(arr,min+1,max,key);

	}
}