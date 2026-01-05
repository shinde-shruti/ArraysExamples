//prgm for sort the even and odd elements seperatly
import java.util.Arrays;
class SortingEvenOdd{
	public static void main(String[] args) {
		int []arr={1,2,4,3,6,5,7,8,9};
		System.out.println("Before : "+Arrays.toString(arr));
		int cnt=arr.length;
		for (int i=0;i<cnt ;i++ ) {
			cnt--;
			
			if (arr[i]%2==0) {
				int j=i+1;
				while(j<arr.length-1){
					if (arr[j]%2!=0) {
						break;
					}
					j++;
				}
				int temp=arr[j];
				for (int k=j;k>=i ;k-- ) {
					arr[k]=arr[k-1];
				}
				arr[i]=temp;
			}
		}
		System.out.println("After :"+Arrays.toString(arr));
	}
}