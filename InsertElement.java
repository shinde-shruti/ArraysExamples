//prgm for insert the given element at the given index
import java.util.Arrays;
class InsertElement{
	public static void main(String[] args) {
		int []arr={1,2,3,4,5,6};
		System.out.println(Arrays.toString(arr));
		int []arr1=insertElement(arr,10,2);
		System.out.println(Arrays.toString(arr1));
	}
	public static int[] insertElement(int []arr ,int ele,int index ){
		int []arr1=new int [arr.length+1];
		for (int i=0;i<arr1.length ;i++ ) {
			if (i<index) {
				arr1[i]=arr[i];
			}
			else if(i==index){
				arr1[i]=ele;
				
			}
			else{
				arr1[i]=arr[i-1];
			}
		}
		return arr1;
	}
}