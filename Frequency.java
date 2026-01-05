//prg for find the frequency of array elements
import java.util.Arrays;
class Frequency{
	public static void main(String[] args) {
		int []arr1={10,20,30,20,40,30,40,50,40,60,70};
		int []frequencyArr=findFrequency(arr1);


	}
	public static int [] findFrequency(int []arr1){
		int []frequencyArr=new int [arr1.length];
		for (int i=0;i<arr1.length ;i++ ) {
			if (frequencyArr[i]!=-1) {
				int cnt=0;
				for (int j=i+1;j<arr1.length ;j++ ) {
					if (arr1[i]==arr1[j]) {
						cnt++;
						frequencyArr[j]=-1;
					}
				}
				frequencyArr[i]=cnt;
			}
		}
		for (int i=0;i<frequencyArr.length ;i++ ) {
			if (arr1[i]!=-1) {
				System.out.println(arr1[i]+" repeated for "+frequencyArr[i]+" length.");
			}
		}
		return frequencyArr;
	}

}