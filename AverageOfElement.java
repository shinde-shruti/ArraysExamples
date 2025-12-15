//prg for average of element of an array
class AverageOfElement{
	public static void main(String[] args) {
		byte []arr={10,20,30,40,50};
		int avg=0;
		for (byte ele : arr ) {
			avg+=ele/arr.length;
		}
		System.out.println(avg);
	}
}