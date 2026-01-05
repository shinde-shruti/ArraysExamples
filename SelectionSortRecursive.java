//prgm for selection sort by recursive
import java.util.Arrays;
class SelectionSortRecursive{
	
		public static void main(String[] args) {
		int arr[]={3,5,2,5,7,2,1,0,8,6,9};
		System.out.println("before : "+Arrays.toString(arr));
		selectionSort(arr,arr.length,0);
		System.out.println("After : "+Arrays.toString(arr));

	}
	public static void selectionSort(int []arr,int n,int i){
		if(i>n-1) return;
		//int min=i;
			innerIteration(arr,n,i,i+1);
		selectionSort(arr,n,++i);
	}
	public static  void innerIteration(int arr[],int n,int i,int j){
		if(j>n-1) return;
		     int min=i;
				if(arr[min]>=arr[j])
					min=j;
			int temp=arr[min];
			arr[min]=arr[i];
			arr[i]=temp;
			innerIteration(arr,n,i,++j);
		
	}
	
}