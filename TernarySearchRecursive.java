//prgm for ternary search in Recursive approch
import java.util.Arrays;
class TernarySearchRecursive{
	public static void main(String[] args) {
		int []arr=new int [20];
		for (int i=0;i<arr.length;i++ ) {
			arr[i]=(int)(Math.random()*100);
		}
		Arrays.sort(arr);
			System.out.println(Arrays.toString(arr));
			int key=3;
			int pos=ternarySearch(arr,0,arr.length-1,key);
			System.out.println(key+" :"+pos);
         }

         public static int ternarySearch(int arr [],int low,int high,int key){
		  
		  if(low>high) return -1;
		  
		  	int mid1=low+(high-low)/3;
		  	int mid2=high-(high-low)/3;
            
            if(arr[mid1]==key) return mid1;
            if(arr[mid2]==key) return mid2;

            if(key<arr[mid1]) return ternarySearch(arr,low,mid1-1,key);
              else  if(key>arr[mid2]) return ternarySearch(arr,mid2+1,high,key);
             else {
             return ternarySearch(arr,mid1+1,mid2-1,key);
             }
	}
}