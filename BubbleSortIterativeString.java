import java.util.Arrays;
class BubbleSortIterativeString{
	public static void main(String[] args) {
		String arr[]={"SURESH","RAMESH","GANESH","MUKESH","RAJESH"};
		System.out.println("before : "+Arrays.toString(arr));
		bubbleSort(arr,arr.length);
		System.out.println("After : "+Arrays.toString(arr));

	}
	public static void bubbleSort(String arr[],int n){
		for (int i=0;i<n-1 ;i++ ) {
			for (int j=i+1;j<n ;j++ ) {
				if ((arr[i].compareTo(arr[j])>0) ){
					String temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
				}
			}
		}
	}
}