//prgm for insertion algorithm using recursive approach
import java.util.Arrays;
class InsertionSortRecursive{
	public static void main(String[] args) {
		int arr[]={3,5,2,5,7,2,1,0,8,6,9};
		System.out.println("before : "+Arrays.toString(arr));
		insertionSort(arr,arr.length,1);
		System.out.println("After : "+Arrays.toString(arr));

	}
	public static void insertionSort(int arr[],int n,int i){
		if(i>=n) return ;
			innerIteration(arr,n,i,i-1);
			insertionSort(arr,n,++i);
		}
	
	public static void innerIteration(int arr[],int n,int i,int j){
		  if(i<0) return;
			int key=arr[i];
			if(j>=0 && arr[j]>key){
				arr[j+1]=arr[j];
				j--;
				arr[j+1]=key;
				innerIteration(arr,n,i,--j);
			
			//arr[j+1]=key;
		}
			//innerIteration(arr,n,i,j-1);
	}
}