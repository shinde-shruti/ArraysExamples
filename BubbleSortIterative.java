//prgm for bubble sort using the iterative way
import java.util.Arrays;
class BubbleSortIterative{
	public static void main(String[] args) {
		int arr[]={3,5,2,5,7,2,1,0,8,6,9};
		System.out.println("before : "+Arrays.toString(arr));
		bubbleSort(arr,arr.length);
		System.out.println("After : "+Arrays.toString(arr));

	}
	public static void bubbleSort(int []arr,int n){
		for (int i=0;i<n-1 ;i++ ) {
			for (int j=i+1;j<n ;j++ ) {
				if (arr[i]>=arr[j]) {
					int temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
				}
			}
		}
	}
}