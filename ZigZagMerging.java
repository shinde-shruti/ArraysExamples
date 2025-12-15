//prg for merging an array in ZIG ZAg way
import java.util.Arrays;
class ZigZagMerging{
	public static void main(String[] args) {
		int []a={10,20,30,40};
		int []b={50,60,70};
        int []c=new int [a.length+b.length];
        
          System.out.println(Arrays.toString(c));
          int max=a.length<b.length?b.length:a.length;
          for (int i=0,indx=0;i<max ;i++ ) {
          if(i<a.length)
          	c[indx++]=a[i];
          if(i<b.length)
          	c[indx++]=b[i];
          }
        System.out.println("c : "+Arrays.toString(c));


	}
}