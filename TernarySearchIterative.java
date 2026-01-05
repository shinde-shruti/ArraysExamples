//prgm for ternary search in iterative approch
import java.util.Arrays;
class TernarySearchIterative{
	public static void main(String[] args) {
		int []arr=new int [20];
		for (int i=0;i<arr.length;i++ ) {
			arr[i]=(int)(Math.random()*100);
		}
		Arrays.sort(arr);
			System.out.println(Arrays.toString(arr));
			int key=10;
			int pos=ternarySearch(arr,arr.length-1,key);
			System.out.println(key+" :"+pos);
         }

         public static int ternarySearch(int arr [],int n,int key){
		  int low=0;
		  int high=n;
		  while(low<=high){
		  	int mid1=low+(high-low)/3;
		  	int mid2=high-(high-low)/3;
            
            if(arr[mid1]==key) return mid1;
            if(arr[mid2]==key) return mid2;

            if(key<arr[mid1]) high=mid1-1;
              else  if(key>arr[mid2]) low=mid2+1;
             else {
             	low=mid1+1;
             	high=mid2-1;
             }

		  }
		  return -1;
	}
}