//prgm for remove an element of index from array 
import java.util.Arrays;
class RemoveElement
{
	public static void main(String[] args) 
	{
		int arr[]={2,4,6,8,10};
		System.out.println(Arrays.toString(arr));
		int []arr1=removedElement(arr,7);
		System.out.println(Arrays.toString(arr1));
	}

	public static int [] removedElement(int arr[],int index)
	{
		if (index>=0 && index<arr.length) 
		{
			int []arr1=new int [arr.length-1];
				for (int i=0;i<arr.length ;i++ )
				 {
				   if (i<index) 
				   {
						arr1[i]=arr[i];
					}
					else if(i>index)
					{
                       arr1[i-1]=arr[i];
					}
				}
				return arr1;		
		}
		else
		 return arr;	
	}
}