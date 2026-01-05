//prgm for insertion by iterative approach
import java.util.Arrays;
class InsertionSortIterative{
	public static void main(String[] args) {
		int arr[]={3,5,2,5,7,2,1,0,8,6,9};
		System.out.println("before : "+Arrays.toString(arr));
		insertionSort(arr,arr.length);
		System.out.println("After : "+Arrays.toString(arr));

	}
	public static void insertionSort(int arr[],int n){
		for (int i=1;i<n ;i++ ) {
			int j=i-1;
			int key=arr[i];
			while(j>=0 && arr[j]>key){
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=key;
		}
	}
}