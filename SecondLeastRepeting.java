//prgm for find the frequency fron an array
import java.util.Arrays;
class SecondLeastRepeting{
	public static void main(String[] args) {
		int []arr={2,3,4,5,6,3,5,5,5,3};
		System.out.println(Arrays.toString(arr));
		System.out.println();
	   boolean [] trace=new boolean[arr.length];
	   int max1=Integer.MAX_VALUE;int max2=Integer.MAX_VALUE;int i;
	   for ( i=0;i<arr.length ;i++ ) {
	   	    if(trace[i])continue; int cnt=1;
	   	    for (int j=i+1;j<arr.length ;j++ ) {
	   	    	if (arr[i]==arr[j]) {
	   	    		cnt++;
	   	    		trace[j]=true;	   	    	
	   	    	}
	   	    }
      if (cnt>1) {
      	if (arr[i]<max1) {
      		max2=max1;
      		max1=arr[i];
      	}
      	else if(arr[i]<max2 && arr[i]!=max2){
      		max2=arr[i];
      	}
      }
	}
	System.out.println(max2);
}
}