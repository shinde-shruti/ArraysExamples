//prgm for the product of  an array
class ProductOfElement{
	public static void main(String[] args) {
		int []arr={2,4,6,8};
		int prod=1;
		for ( int ele:arr)
		prod*=ele;
		System.out.println("Product of an Array : "+prod); 
	}
}