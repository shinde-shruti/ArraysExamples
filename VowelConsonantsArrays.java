//prgm to store store the vowels and consonants in two different array
import java.util.Arrays;
class VowelConsonantsArrays{
	public static void main(String[] args) {
		char []arr1=new char[26];
		
		System.out.println();
		int vCount=0,cCount=0;//variables for count the vowels and consonants
		for (char i=1,cnt=0; ;i++ ) {
			char ch1=(char)(Math.random()*100);
			if(ch1>=65 && ch1<=90){
					arr1[cnt++]=ch1;
					if(ch1=='A'|| ch1=='E'|| ch1=='I'|| ch1=='O'|| ch1=='U')
             vCount++;
					else
						cCount++;
			}
			if(cnt==26) break;
		}
		System.out.println("Character Array : "+Arrays.toString(arr1));
		
        int v=0,c=0;//index variables for vowel and consonants array.
        char [] vowelArr=new char[vCount];
        char []consonantArr=new char[cCount];
        for (int i=0;i<arr1.length ;i++ ) {
        	if (arr1[i]=='A'||arr1[i]=='I'||arr1[i]=='E'||arr1[i]=='O'||arr1[i]=='U')
                 vowelArr[v++]=arr1[i];
        	else
        		   consonantArr[c++]=arr1[i];
        }
		System.out.println("Vowel Array : "+Arrays.toString(vowelArr));
		System.out.println("Consonant Array : "+Arrays.toString(consonantArr));
		



	}
}