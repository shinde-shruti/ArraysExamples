import java.util.Arrays;
class unique{
	public static void main(String[] args) {
		int []arr={2,3,4,5,6,3,5,5,5,3};
		System.out.println(Arrays.toString(arr));
		System.out.println();
	   boolean [] trace=new boolean[arr.length];
	     int cnt=1;
	   int unicnt=0;
	   for ( int i=0;i<arr.length ;i++ ) {
	   	    if(trace[i])continue;   //int cnt=1;
	   	    for (int j=i+1;j<arr.length ;j++ ) {
	   	    	if (arr[i]==arr[j]) {
	   	    		cnt++;
	   	    		trace[j]=true;	   	    	
	   	    	}
	   	    }
        if(cnt==1){
        	unicnt++;
			
		}
	   	}
int uni[]=new int[unicnt];
  for(int i=0,l=0;i<arr.length;i++){
  	if(cnt==1){
			uni[l]=arr[i];
		   l++;
		}
  }
  System.out.println(Arrays.toString(uni));

	  }
	}