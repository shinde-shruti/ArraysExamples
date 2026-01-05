//prg for remove  the duplicate from an array elements
import java.util.Arrays;
class removeDuplicate{
	public static void main(String[] args) {
		int []arr1={10,20,30,20,40,30,40,50,40,60,70};
		//int []frequencyArr=findFrequency(arr1);
		
		int []newArr=removeDuplicate(arr1);
		System.out.println(Arrays.toString(newArr));
		

	}
	public static int [] removeDuplicate(int []arr1){
		int []frequencyArr=new int [arr1.length];
		int countDupli=0;
		for (int i=0;i<arr1.length ;i++ ) {
			if (frequencyArr[i]!=-1) {
				int cnt=0;
				for (int j=i+1;j<arr1.length ;j++ ) {
					if (arr1[i]==arr1[j]) {
						cnt++;
						frequencyArr[j]=-1;
						countDupli++;
					}
				}
				frequencyArr[i]=cnt;
			}
		}

		int newArr[]=new int [arr1.length-countDupli];
		for (int i=0,j=0;i<arr1.length ;i++ ) {
			 if(frequencyArr[i]!=-1){
			 	newArr[j]=arr1[i];
			 	j++;
			 }
		}
		return newArr;
	}

}