//prgm for initialize an array of unique value from 20 to 60 using random function
import java.util.Arrays;
class RandomDigit{
	public static void main(String[] args) {
	int []arr1=new int[40];
		System.out.println("Berofe initialize : "+Arrays.toString(arr1));
		System.out.println();
		for (int i=1,cnt=0; ;i++ ) {
			int num=(int)(Math.random()*100);
			if(num>20 && num<=60){
				if(!(checkNumber(arr1,num)))
					arr1[cnt++]=num;
			}
			if(cnt==40) break;
		}
		System.out.println("After initialize : "+Arrays.toString(arr1));
	}
	public static boolean checkNumber(int []arr1,int num){
		for(int ele:arr1)
			if(ele==num) return true;
		return false;
	}
}