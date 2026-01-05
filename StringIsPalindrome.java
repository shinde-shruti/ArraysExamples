class StringIsPalindrome{
	public static void main(String[] args) {
		
		
	    isPalindrome(args[0]);
		//System.out.println(isPalindrome(op));
	}
	public static void isPalindrome(String str){
       String rev="";
      for (int i=str.length()-1;i>=0 ;i-- ) {
      	rev=rev+str.charAt(i);
      	

      }
      if (str.equals(rev)) {
      		System.out.println(str+" is the palindrom String");
      	}
      	else
      		System.out.println(str+" is not the palindrom String");
	}
}