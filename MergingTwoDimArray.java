//prgm for merging two dimensional array into one dimensional
import java.util.Arrays;
class MergingTwoDimArray{
	public static void main(String[] args) {
		int [][]arr={{1,2,3},{4,5,6,7}};
		System.out.println(Arrays.deepToString(arr));
		int size=0;
		for (int []arr1:arr ) size+=arr1.length;

		int [] newArr=new int [size];
		int index=0;//index for newArray
		for(int []arr1:arr)
			for(int ele:arr1)
				newArr[index++]=ele;
		System.out.println(Arrays.toString(newArr));

	}
}