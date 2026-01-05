//prgm for bubble sort using the recursive way
import java.util.Arrays;
class BubbleSortRecursive{
	public static void main(String[] args) {
		int arr[]={3,5,2,5,7,2,1,0,8,6,9};
		System.out.println("before : "+Arrays.toString(arr));
		bubbleSort(arr,arr.length,0);
		System.out.println("After : "+Arrays.toString(arr));

	}
	public static void bubbleSort(int []arr,int n,int i){
		if(i>n-1) return;
			innerIteration(arr,n,i,i+1);
		bubbleSort(arr,n,++i);
	}
	public static  void innerIteration(int arr[],int n,int i,int j){
		if(j>n-1) return;
		
				if (arr[i]>=arr[j]) {
					int temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
			}
			innerIteration(arr,n,i,++j);
		
	}
}