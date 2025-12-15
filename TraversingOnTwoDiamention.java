//prgm for traversing an array on 2d Array
class TraversingOnTwoDiamention{
	public static void main(String[] args) {
		//using for loop
		int [][]arr={{10,20,30},{40,50},{60,70,80}};

		for (int i=0;i<arr.length ;i++ ) {
			for (int j=0;j<arr[i].length ;j++ ) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
        System.out.println("_______________________");
		//using while loop
		int [][]arr1={{100,200,300},{400,500},{600,700,800}};

		int k=0;
		while(k<arr1.length){
			int l=0;
			while(l<arr1[k].length){
				System.out.print(arr1[k][l]+" ");
				l++;
			}
			k++;
			System.out.println();
		}
        System.out.println("_______________________");

		//using do while loop

		int [][]arr2={{101,201,301},{401,501},{601,701,801}};
          int a=0;
          do{
          	int b=0;
          	do{
          		System.out.print(arr2[a][b]+" ");
          		b++;
          	}while(b<arr2[a].length);
          	a++;
          	System.out.println();
          }while(a<arr2.length);
          
        System.out.println("_______________________");
          

          // using forEach loop
		   int [][]ar={{1,2,3},{4,5},{6,7,8,9}};

		   for(int []ar1:ar){
		   	for(int ele :ar1){
		   		System.out.print(ele+" ");
		   	}
		   	System.out.println();
		   }

	
	}
}