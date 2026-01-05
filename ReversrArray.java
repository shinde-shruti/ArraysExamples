//prgm for reverse an array using two pointer
import java.util.Arrays;
class ReversrArray{
	public static void main(String[] args) {
		//1st way.
		int []arr={1,2,3,4,5,6,7};
		System.out.println(Arrays.toString(arr));
        for(int i=0,j=arr.length-1;i<arr.length/2 ;i++,j-- ) {
        	int temp=arr[i];
        	arr[i]=arr[j];
        	arr[j]=temp;
        }
		System.out.println(Arrays.toString(arr));
		System.out.println("------------------");
		//2nd way adding reverse elements in new array
		int []arr1={2,4,6,8,10};
		int []newArr1=new int[arr1.length];
		System.out.println(Arrays.toString(arr1));
        int i=0;
        while(i<arr1.length){
        	newArr1[i]=arr1[arr1.length-1-i];
        	i++;
        }
		System.out.println(Arrays.toString(newArr1));
       System.out.println("----------------------");

       //3nd way adding reverse elements in new array using two pointer
		int []arr2={2,4,6,8,10};
		int []newArr2=new int[arr2.length];
		System.out.println(Arrays.toString(arr2));
        int ii=0;int j=arr2.length-1;
        while(ii<j){
        	newArr2[j]=arr2[ii];
        	newArr2[ii]=arr2[j];
        	ii++;j--;
        }
		System.out.println(Arrays.toString(newArr2));
       System.out.println("----------------------");
        
	}
}