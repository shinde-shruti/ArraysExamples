//prgm for markers sording on the basis of attributes
class Markers{
	String brand;
	String color;
	double price;

	Markers(String brand,String color,double price){
		this.brand=brand;
		this.color=color;
		this.price=price;

	}

	public String toString(){
		return "Brand : "+brand+", Color : "+color+" price : "+price;
	}
	
}
class DriverBubbleSort{
	public static void main(String[] args) {
		Markers m1=new Markers("camlin","Black",23.60);
		Markers m2=new Markers("Doms","Blue",20.40);
		Markers m3=new Markers("camlin","Red",35.29);
		Markers m4=new Markers("Doms","Green",33.19);

		Markers[]Markerss={m1,m2,m3,m4};

		for (; ; ) {
			System.out.println("1.Brand A");
			System.out.println("2.Brand D");
			System.out.println("3.Color A");
			System.out.println("4.Color D");
			System.out.println("5.price A");
			System.out.println("6.price D");
			System.out.println("\n Enter an option");

			switch (new java.util.Scanner(System.in).nextInt()) {
			case 1->brandAscending(Markerss,Markerss.length);
			case 2->brandDescending(Markerss,Markerss.length);
			case 3->colorAscending(Markerss,Markerss.length);
			case 4->colorDescending(Markerss,Markerss.length);
			// case 5->priceAscending(Markerss,Markerss.length);
			// case 6->priceDescending(Markerss,Markerss.length);
			default-> System.out.println("invalid option");
				
			}
			for(Markers ele:Markerss){
				System.out.println(ele);
			}
		}
	}

	public static void brandAscending(Markers[]arr,int n){
		for (int i=0;i<n-1 ;i++ ) {
			for (int j=i+1;j<n ;j++ ) {
				if ((arr[i].brand.compareTo(arr[j].brand)>0) ){
					Markers temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
				}
			}
		}
	}
	public static void brandDescending(Markers[]arr,int n){
		for (int i=0;i<n-1 ;i++ ) {
			for (int j=i+1;j<n ;j++ ) {
				if ((arr[i].brand.compareTo(arr[j].brand)<0) ){
					Markers temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
				}
			}
		}
	}
	public static void colorAscending(Markers[]arr,int n){
		for (int i=0;i<n-1 ;i++ ) {
			for (int j=i+1;j<n ;j++ ) {
				if ((arr[i].brand.compareTo(arr[j].brand)>0) ){
					Markers temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
				}
			}
		}
	}
	public static void colorDescending(Markers[]arr,int n){
		for (int i=0;i<n-1 ;i++ ) {
			for (int j=i+1;j<n ;j++ ) {
				if ((arr[i].color.compareTo(arr[j].color)<0) ){
					Markers temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
				}
			}
		}
	}
	public static void priceAscending(Markers[]arr,int n){
		for (int i=0;i<n-1 ;i++ ) {
			for (int j=i+1;j<n ;j++ ) {
				if ((arr[i].price<=arr[j].price) ){
					double temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
				}
			}
		}
	}
	public static void priceDescending(Markers[]arr,int n){
		for (int i=0;i<n-1 ;i++ ) {
			for (int j=i+1;j<n ;j++ ) {
				if ((arr[i].price>=arr[j].price) ){
					double temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
				}
			}
		}
	}
}