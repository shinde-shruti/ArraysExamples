//prgm for exponential search
import java.util.Arrays;
class ExponentialSearchRecursive{
	public static void main(String[] args) {
		int []arr=new int [20];
		for (int i=0;i<arr.length;i++ ) {
			arr[i]=(int)(Math.random()*100);
		}
		Arrays.sort(arr);
			System.out.println(Arrays.toString(arr));
			int key=10;
			int pos=exponentialSearch(arr,arr.length-1,key,0);
			System.out.println(key+" :"+pos);
         }

          public static int exponentialSearch(int arr [],int n,int key,int i){
		  
		  if(i==n) return -1;
		  if(i<n && key>arr[i]){
		       i*=2;
		  }
		  return binarySearch(arr,key,i/2,Math.min(n,i));
	}
   
          public static int binarySearch(int arr [],int key,int min,int max){
              if(min>max) return -1;
		          int mid=(max+min)/2;

		   if(arr[mid]==key) return  mid;
		   else if(key<arr[mid]) return binarySearch(arr,key,min,mid-1);
		   else  return binarySearch(arr,key,mid+1,max);
       }
}
