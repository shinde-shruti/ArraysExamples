//prgm for sentinal search
import java.util.Arrays;
class SentinelSearch{
	public static void main(String[] args) {
		int []arr=new int [20];
		for (int i=1;i<arr.length;i++ ) arr[i-1]=i;
			System.out.println(Arrays.toString(arr));
			int key=0;
			int pos=sentinelSearch(arr,arr.length,key);
			System.out.println(key+" :"+pos);
         } 

          public static int sentinelSearch(int arr [],int n,int key)
          {
		    int last=arr[n-1];//last ele places
            arr[n-1]=key;//sentinel placed at last index

            int i=0;
            while(arr[i]!=key)i++;

            arr[n-1]=last;//sentinel replaced last ele

            if(i<n-1 || last==key)return i;
            else return -1;
	}

}