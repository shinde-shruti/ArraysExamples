//prg for sum of even elements or odd elements
class SumOfEvenOddElement{
	public static void main(String[] args) {
		int []arr={1,2,3,4,5,6,7,8};
		int evenSum=0,oddSum=0;
		for(int ele:arr){
			if(ele%2==0)
				evenSum+=ele;
			else
				oddSum+=ele;
		}
		System.out.println("SUm of even Element : "+evenSum);
		System.out.println("SUm of odd Element : "+oddSum);

	}
}