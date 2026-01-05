//prgm for find the frequency fron an array
import java.util.Arrays;
class FrequencyArray{
	public static void main(String[] args) {
		int []arr={2,3,3,3,4,4,4,4,4,4,5,6,3,5,2,6,1,5};
		System.out.println(Arrays.toString(arr));
		System.out.println();
	   boolean [] trace=new boolean[arr.length];
	   int count=0;int max=Integer.MIN_VALUE;
	   for (int i=0,cnt=1;i<arr.length ;i++,cnt=1 ) {
	   	    if(trace[i])continue;
	   	    for (int j=i+1;j<arr.length ;j++ ) {
	   	    	if (arr[i]==arr[j]) {
	   	    		cnt++;
	   	    		trace[j]=true;	   	    	
	   	    	}
	   	    }

        if(cnt>arr.length/2){
        System.out.println(arr[i]);
        }
	}

}
}