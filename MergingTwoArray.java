//prgm for merging two different array into one Array
import java.util.Arrays;
class MergingTwoArray{
	public static void main(String[] args) {
		//1st way seperataly adding one by one 
		int []a={10,20,30,80,90};
		System.out.println("a : "+Arrays.toString(a));
		int []b={40,50,60,70};
		System.out.println("b : "+Arrays.toString(b));

		int []c=new int[a.length+b.length];
        //add elements of Array a:
		// int index=0;
		// for (int i=0;i<a.length ;i++ ) {
		// 	c[index++]=a[i];
		// }
		// //System.out.println("C : "+Arrays.toString(c));
        // //add elements of Array b:
		// for (int i=0;i<b.length ;i++ ) {
		// 	c[index++]=b[i];
		// }
		// System.out.println("C : "+Arrays.toString(c));
       

       //2nd way 
		int aa=0;//index for a
		int bb=0;//index for b

		for (int i=0;i<c.length ;i++ ) {
			if (i<a.length) {
				c[i]=a[aa];
				aa++;
			}
			else{
				c[i]=b[bb];
				bb++;
			}
		}
		System.out.println("C : "+Arrays.toString(c));
		
	}
}