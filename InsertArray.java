//prgm for insert the given array at the given index
import java.util.Arrays;
class InsertArray{
	public static void main(String[] args) {
		int []arr={1,2,3,4,5,6};
		int []ar={10,20,30};
		System.out.println(Arrays.toString(arr));
		int []arr1=insertElement(arr,ar,2);
		System.out.println(Arrays.toString(arr1));
	}
	public static int[] insertElement(int []arr ,int []ar,int index ){
		int []arr1=new int [arr.length+ar.length];
		for (int i=0;i<arr1.length ;i++ ) {
			if (i<index) {
				arr1[i]=arr[i];
			}
			else if(i-index<ar.length){
				arr1[i]=ar[i-index];
				
			}
			else{
				arr1[i]=arr[i-ar.length];
			}
		}
		return arr1;
	}
}