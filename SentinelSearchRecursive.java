//prgm for sentinal search
import java.util.Arrays;
class SentinelSearchRecursive{
	public static void main(String[] args) {
		int []arr=new int [20];
		for (int i=1;i<arr.length;i++ ) arr[i-1]=i;
			System.out.println(Arrays.toString(arr));
			int key=10;
			int pos=sentinelSearch(arr,arr.length,key,0);
			System.out.println(key+" :"+pos);
         } 

          public static int sentinelSearch(int arr [],int n,int key,int i){
		   int last=arr[n-1];//last ele places
            arr[n-1]=key;//sentinel placed at last index
    
          if(i==n) return -1;
          arr[n-1]=last;
		if(i<n && arr[i]==key) return i;
		return sentinelSearch(arr,n,key,++i);
	}

}