//prg for Fetching an element using traversing
import java.util.Arrays;
class ArrayTraversing{
	public static void main(String[] args) {
		int []arr={10,20,30,40,50};
		//using for loop (Forward traversing)
		for (int i=0;i<arr.length ;i++ ) {
			System.out.print(arr[i]+" ");
			
		}
		System.out.println(Arrays.toString(arr));
		
        System.out.println();
		//using while loop
		int []aa={100,200,300,400,500};
		int j=0;
		while(j<aa.length){
			System.out.print(aa[j]+" ");
			j++;
		}
		System.out.println();

		//using do while loop
		int bb[]={1,2,3,4,5,6};
		int k=0;
		do{
			System.out.print(bb[k]+" ");
			k++;
		}while(k<bb.length);

         System.out.println();
		//Using for eachLoop
		int [] cc={20,40,60,80};
		for (int ele:cc) {
			System.out.println(ele);
		}
         

         //backword traversing 

		int []p={10,20,30,40,50};
		//using for loop (Forward traversing)
		for (int i=p.length-1;i>=0 ;i-- ) {
			System.out.print(p[i]+" ");
		}
        System.out.println();
		//using while loop
		int []q={100,200,300,400,500};
		int jj=q.length-1;
		while(jj>=0){
			System.out.print(q[jj]+" ");
			jj--;
		}
		System.out.println();

		//using do while loop
		int r[]={1,2,3,4,5,6};
		int kk=r.length-1;
		do{
			System.out.print(r[kk]+" ");
			kk--;
		}while(kk>=0);
		
         System.out.println();
		//Using for eachLoop
		int [] s={20,40,60,80};
		for (int ele:s) {
			System.out.println(ele);
		}
   }
}