//prgm to count the even and odd elements of an array and store it into the different arrays
import java.util.Arrays;
class EvenOddArrays{
	public static void main(String[] args) {
		int []arr={1,2,3,4,5,6,7};
       System.out.println("Array : "+Arrays.toString(arr));
       // int evenCnt=0,oddCnt=0;
       // for (int i=0;i<arr.length ;i++ ) {
       // 	       if (arr[i]%2==0) 
       // 	       	evenCnt++;
       // 	       else
       // 	       	oddCnt++;
       // }
       int ind1=0,ind2=0;
       int []evenArr=new int [arr.length];
       int []oddArr=new int [arr.length];
       for(int ele:arr){
       	if(ele%2==0){
            evenArr[ind1++]=ele;
       	}
       
       else
            oddArr[ind2++]=ele;
        }
        System.out.print("Even Arrya : ");
       System.out.println(Arrays.toString(evenArr));
        System.out.print("Odd Arrya : ");

       System.out.println(Arrays.toString(oddArr));

	}
}