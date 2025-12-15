//prgm for initializ an char array 
import java.util.Scanner;
import java.util.Arrays;
class CharArray{
	public static void main(String[] args) {
		// char arr[]=new char[26];
		// System.out.println("Berofe initialize : "+Arrays.toString(arr));
		// System.out.println();
		// for (char ch='A';ch<='Z' ;ch++ ) {
		// 	arr[ch-65]=ch;
		// }
		// System.out.println("After initialize : "+Arrays.toString(arr));
       

       //using random() and unique char;
		char []arr1=new char[26];
		System.out.println("Berofe initialize : "+Arrays.toString(arr1));
		System.out.println();
		for (char i=1,cnt=0; ;i++ ) {
			char ch1=(char)(Math.random()*100);
			if(ch1>=65 && ch1<=90){
				if(!(checkCharacter(arr1,ch1)))
					arr1[cnt++]=ch1;
			}
			if(cnt==26) break;
		}
		System.out.println("After initialize : "+Arrays.toString(arr1));
	}
	public static boolean checkCharacter(char []arr1,char ch1){
		for(char ele:arr1)
			if(ele==ch1) return true;
		return false;
	}
}