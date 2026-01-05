//prgm for store the given elememt at middle of an array
import java.util.*;
class insertAtMiddle{
	public static void main(String[] args) {
	
	int []arr={10,20,30,50,40};
	 int ele=60;
	int []arr1=new int [arr.length+1];
	for(int i=0;i<arr1.length;i++){
		int mid=arr.length/2;
		if(i<mid){
          arr1[i]=arr[i];
		}
		else if(i==mid){
			arr1[i]=ele;
		}
		else{
			arr1[i]=arr[i-1];
		}
	}
	System.out.println(Arrays.toString(arr1));
  }
}