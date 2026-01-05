import java.util.Arrays;
class RemoveElement1
{
	public static void main(String[] args) 
	{
		int arr[]={2,4,6,8,10};
		System.out.println(Arrays.toString(arr));
		int []arr1=removedElement(arr,4);
		System.out.println(Arrays.toString(arr1));
	}

	public static int [] removedElement(int arr[],int ele)
	{
		int i=0;
		while(i<arr.length){
			if (arr[i]==ele) 
				break;
			else
				i++;
		}
		int []arr1=new int [arr.length-1];
		for (int j=0;j<arr.length ;j++ ) {
			if (j<i) {
			   arr1[j]=arr[j];
			}
			else if(j>i){
               arr1[j-1]=arr[j];
			}
		}
		return arr1;
			
					
	}
}