//prgm for segregate the all element in seperate three array unique,repeate and duplicate
import java.util.Arrays;
class SegregateArray{
	public static void main(String[] args) {
	 int []arr1={10,20,30,20,40,30,40,50,40,60,70};
	 System.out.println(Arrays.toString(arr1));

	 int count[]=new int[arr1.length];
	 int cntRep=0;int cntDup=0;
	 for (int i=0;i<arr1.length ;i++ ) {
	 	if (count[i]!=-1) {
	 		int cnt=0;
	 		for (int j=i+1;j<arr1.length ;j++ ) {
	 			if(arr1[i]==arr1[j]){
	 				cnt++;
	 				count[j]=-1;
	 				cntDup++;
	 			}
	 		}
	 		count[i]=cnt;
	 		if (cnt>0) {
	 			cntRep++;
	 		}
	 	}
	 }
	int[]rep=new int [cntRep];
	int[]dup=new int [cntDup];
	int[]uni=new int [arr1.length-(cntRep+cntDup)];

	for (int i=0,j=0,k=0,l=0;i<arr1.length ;i++ ) {
		if (count[i]==-1) {
			dup[j]=arr1[i];
			j++;
		}
		else if(count[i]>0){
			rep[k]=arr1[i];
			k++;
		}
		else if(count[i]==0){
			uni[l]=arr1[i];
			l++;
		}
	}
	System.out.println("repeated : "+Arrays.toString(rep));
	System.out.println("duplicate : "+Arrays.toString(dup));
	System.out.println("unique : "+Arrays.toString(uni));
  }
}