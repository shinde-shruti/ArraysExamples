//prgm for find even and odd element
class EvenOddElements{
	public static void main(String[] args) {
		int []arr={1,2,3,4,5,6,7,8};
		for(int ele:arr){
			if(ele%2==0){
				System.out.println(ele+" even ");
			}
			else{
				System.out.println(ele+" odd ");
			}
		}
		
		
	}
}