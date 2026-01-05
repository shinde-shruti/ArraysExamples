//prgm for segregate the negative and positive elements of an array
import java.util.Arrays;
class NegativePositiveElements{
	public static void main(String[] args) {
		int []arr={1,-3,4,-2,5,-6,6,9};
		System.out.println(Arrays.toString(arr));
		int negCnt=0,posCnt=0;
		for (int i=0;i<arr.length ;i++ ) {
			  if(arr[i]>0)
			  	posCnt++;
			  else
			  	negCnt++;
		}
		int []negArr=new int [negCnt];
		int []posArr=new int [posCnt];
		int n=0,p=0;
		
        for (int i=0;i<arr.length ;i++ ) {
        	if(arr[i]>0)
        		posArr[p++]=arr[i];
        	else
        		negArr[n++]=arr[i];
        }
		System.out.println("Positive array : "+Arrays.toString(posArr));
		System.out.println("Negative array : "+Arrays.toString(negArr));

	}
}