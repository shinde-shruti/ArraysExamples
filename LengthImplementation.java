//Build in variable length : our own implementation
class LengthImplementation{
	public static void main(String[] args) {
		int [] arr={1,2,3,4,5,6,7};
		int length=0;
		//1st way Using ForLoop
		for (int i=0; ;i++ ) {
			try{
				int a=arr[i];
				length++;
			}
			catch(ArrayIndexOutOfBoundsException ar){
				break;
			}
		}
		System.out.println("Length Of Array :"+length);
		
		//2nd Way using ForEach loop
		int length1=0;
         for (int ele :arr)  
         	length1++;
		 System.out.println("Length Of Array :"+length);
         

	}
}