//prgm for find only the most common prefix
import java.util.Arrays;
class CommonPrefix{
	public static void main(String[] args) {
		String []strs={"reflower","flow","flight"};
		System.out.println(Arrays.toString(strs));
		String op=commonPrefix(strs);

          System.out.println(op);
       
	}
	public static String commonPrefix(String []strs){
       	String str="";
       	String str1="";
       	int min=Integer.MAX_VALUE;
       	for (String ele:strs ) {
       		if (min>ele.length()) {
       			min=ele.length();
       			str1=ele;
       		}
       	}
       	//System.out.println(str1);
       	for (int j=0;j<str1.length() ;j++ ) {
       		char ch=str1.charAt(j);
       		for (int i=0;i<strs.length ;i++ ) {
       			String word=strs[i];
       			if (ch!=word.charAt(j)) {
       				return str;
       			}
       			
       		}
       		str+=ch;
       	}
       	return str;
       }
}