//prgm for union the the array
import java.util.Arrays;
class UnionArray{
	public static void main(String[] args) {
		int []arr1={10,20,30,40,50,60};
		int []arr2={80,10,30,40,70};
     int common=0;
      for (int i=0;i<arr1.length ;i++ ) {
      	for (int j=0;j<arr2.length ;j++ ) {
      		if (arr1[i]==arr2[j]) {
      			common++;
      		}
      	}
      }
      int [] newArr=new int [arr1.length+arr2.length-common];
      int k=0;
      for (int i=0;i<arr1.length ;i++ ) {
      	     newArr[k++]=arr1[i];
      }
      for (int i=0;i<arr2.length ;i++ ) {
      	int cnt=0;
      	for (int j=0;j<arr1.length ;j++ ) {
      		if (arr2[i]==arr1[j]) {
      			cnt++;
      			break;
      		}
      	}
      	if (cnt==0) {
      		newArr[k++]=arr2[i];
      	}
      }
       System.out.println(Arrays.toString(newArr));
    
	}
}