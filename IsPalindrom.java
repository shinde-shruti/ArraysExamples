//prgm for check whether the array is palindrom or not 
class IsPalindrom{
	public static void main(String[] args) {
		int []arr={1,2,3,3,2,1,0};
		int i=0,j=arr.length-1;
		while(i<j){
			if (arr[i]!=arr[j]) {
				break;
			}
			i++;
			j--;
		}
		if (i<j) {
			System.out.println("This array not palindrom.");
		}
		else{
			System.out.println("This array is plaindrom.");
		}
	}
}