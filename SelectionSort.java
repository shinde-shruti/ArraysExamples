//prgm for selection sort
import java.util.Arrays;
class SelectionSort{
	
		public static void main(String[] args) {
		int arr[]={3,5,2,5,7,2,1,0,8,6,9};
		System.out.println("before : "+Arrays.toString(arr));
		selectionSort(arr,arr.length);
		System.out.println("After : "+Arrays.toString(arr));

	}
	public static void selectionSort(int arr[],int n){
		for (int i=0;i<n-1 ;i++ ) {
			int min=i;
			for (int j=i+1;j<n ;j++ ) {
				if(arr[min]>=arr[j])
					min=j;
			}
			int temp=arr[min];
			arr[min]=arr[i];
			arr[i]=temp;
		}
	}
	
}