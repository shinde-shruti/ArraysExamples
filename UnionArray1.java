//prgm for union array
import java.util.Arrays;
class UnionArray1{
	public static void main(String[] args) {
		int []arr1={10,20,30,40,50};
		int arr2={10,20,50,60,70};int cnt=0;
		for (int i=0;i<arr1.length ;i++ ) {
			 for (int j=0;j<arr2.length ;j++ ) {
			 	if (arr1[i]==arr2[j]) {
			 		cnt++;
			 	}
			 }
		}
		int newArr[]=new int [arr1.length+cnt];
		for (int i=0;i<arr1.length ;i++ ) {
			   newArr[i]=arr1[i];
			}
			for (int j=0;<arr2.length ;j++ ) {
			   newArr[j]=arr1[i];
			}
			
		}
		System.out.println(Arrays.toString(newArr));
	
}