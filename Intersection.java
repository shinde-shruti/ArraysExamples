//prgm for intersect the array
import java.util.Arrays;
class Intersection{
	public static void main(String[] args) {
		int []arr1={10,20,30,40,50,60};
		int []arr2={10,30,40,70};
     int common=0;
      for (int i=0;i<arr1.length ;i++ ) {
      	for (int j=0;j<arr2.length ;j++ ) {
      		if (arr1[i]==arr2[j]) {
      			common++;
      		}
      	}
      }
      int newArr[]=new int [common];
      int k=0;
      for (int i=0;i<arr1.length ;i++ ) {
      	  for (int j=0;j<arr2.length ;j++ ) {
      	  	if (arr1[i]==arr2[j]) {
      	  		newArr[k++]=arr1[i];
      	  	}
      	  }
      }
      System.out.println(Arrays.toString(newArr));
	}
}