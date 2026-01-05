//prgm for varargs to calculate the percentage of student
import java.util.*;
class CalculatePercentage{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("ENter the name of student :");
		String name= sc.next();
		System.out.print("ENter the contact of student :");
		long conatct= sc.nextLong();
		System.out.print("ENter the marks of subject 1 :");
		int mark1= sc.nextInt();
		System.out.print("ENter the marks of subject 2 :");
		int mark2= sc.nextInt();
		System.out.print("ENter the marks of subject 3 :");
		int mark3= sc.nextInt();
		System.out.print("ENter the marks of subject 4 :");
		int mark4= sc.nextInt();
		System.out.print("ENter the marks of subject 5 :");
		int mark5= sc.nextInt();
		double per=percentage(name,conatct ,mark1,mark2,mark3,mark4,mark5);
		System.out.println("percentage :"+per);

	}
	public static double percentage(String name,long conatct,int ... subject){
		System.out.println("name of student : "+name);
		System.out.println("Contact no  : "+conatct);
		double sum=0;
		for (int i=0;i<subject.length ;i++ ) {
			sum+=subject[i];
		}
		double per=(sum/500)*100;
		return per;
	}
}