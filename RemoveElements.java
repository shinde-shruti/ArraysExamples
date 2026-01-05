import java.util.Arrays;
class RemoveElements
{
	public static void main(String[] args) 
	{
		int arr[]={2,4,6,2,8,10};
		System.out.println(Arrays.toString(arr));
		int []arr1=removedElementRange(arr,0,5);
		System.out.println(Arrays.toString(arr1));
	}

	public static int [] removedElementRange(int arr[],int startInd,int endInd)
	{
		
		if (startInd>=0 && endInd<=arr.length) 
		{
			int []arr1=new int [arr.length-(endInd-startInd)];
				for (int i=0;i<arr.length ;i++ )
				 {
				   if (i<startInd) 
				   {
						arr1[i]=arr[i];
					}
					else if(i==startInd){
						i=endInd;
					}
					else 
					{
                       arr1[i-(endInd-startInd)]=arr[i];
					}
				}
				return arr1;		
		}
		else
		 return arr;

			
					
	}
}