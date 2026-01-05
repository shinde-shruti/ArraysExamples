//prgm for create an non primitive Array 
import java.util.Arrays;
class Student{
	String name;
	int id;
	int age;
	String coll;
	double per;

	Student(String name,int id,int age,String coll,double per){
		this.name=name;
		this.id=id;
		this.age=age;
		this.coll=coll;
		this.per=per;
	}
	public String toString(){
		return "[ Name:"+name+",Id:"+id+",Age:"+age+",college:"+coll+",percentage:"+per+"]";
	}
}
class StudentDriver{
	public static void main(String[] args) {
		Student []std=new Student[4];
        std[0]=new Student("shruti",101,22,"ITM",78.9);
        std[1]=new Student("Pooja",102,21,"MGM",80.3);
        std[2]=new Student("Rupali",103,23,"MIT",90.0);
        std[3]=new Student("Sakshi",104,20,"Modern",65.7);

        Student []std1=new Student[3];
        std1[0]=new Student("rani",201,22,"ITM",75.2);
        std1[1]=new Student("manasi",202,21,"MGM",88.1);
        std1[2]=new Student("suraj",203,23,"MIT",99.0);
        
        showStudent(std);
        System.out.println();
        System.out.println(findTopper(std));
        System.out.println();
        Student[]newArr=merge(std,std1);
        System.out.println(Arrays.toString(newArr));
        System.out.println();
        System.out.println(youngestStudent(newArr));
        System.out.println("sorted array by name:");
        Student []nameArr=removeById(newArr,102);
        System.out.println(Arrays.toString(nameArr));
        System.out.println();
        Student s=new Student("rohit",301,24,"sp",56.9);
        Student []newArr1=insertStudent(newArr,s,2);
		System.out.println(Arrays.toString(newArr1));

          
	}
	public static void showStudent(Student[]std){
    
        	for (int i=0;i<std.length ;i++ ) {
        		System.out.println(std[i]);
        	}
      }

      public static Student findTopper(Student[]std){
      	double max=0;
      	Student result=null;
      	for (int i=0;i<std.length ;i++ ) {
      		if (std[i].per>max) {
      			max=std[i].per;
      			result=std[i];
      		}
      		
      	}
      	return result;
      }
	

	public static Student[] merge(Student [] std, Student []std1){
		Student []newArr= new Student[std.length+std1.length];
		for (int i=0;i <newArr.length;i++ ) {
			if (i<std.length) {
				newArr[i]=std[i];
			}
			else{
				newArr[i]=std1[i-std.length];
			}
		}
		return newArr;
	}

	public static Student youngestStudent(Student []newArr){
		int minAge=newArr[0].age;
		Student result=null;
		for (int i=0;i<newArr.length ;i++ ) {
			if (newArr[i].age<minAge) {
				minAge=newArr[i].age;
				result=newArr[i];
			}
		}
		return result;
	}

	public static Student [] removeByName(Student []newArr, String name){
      int i=0;
      Student result=null;
      while (i<newArr.length) {
      	if (newArr[i].name.equals(name)) {
      		break;
      	    }
      	i++;
      }
      if (i==newArr.length) {
      	return newArr;
      }
     Student []nameArr=new Student[newArr.length-1];
      	for (int j=0;j<newArr.length ;j++ ) {
      		if (j<i) {
      			nameArr[j]=newArr[j];
      		}
      		else if(j>i){
      			nameArr[j-1]=newArr[j];
      		}
      	}
      	return nameArr;
      }

      public static Student [] removeById(Student []newArr, int id){
      int i=0;
      Student result=null;
      while (i<newArr.length) {
      	if (newArr[i].id==id) {
      		break;
      	    }
      	i++;
      }
      if (i==newArr.length) {
      	return newArr;
      }
     Student []nameArr=new Student[newArr.length-1];
      	for (int j=0;j<newArr.length ;j++ ) {
      		if (j<i) {
      			nameArr[j]=newArr[j];
      		}
      		else if(j>i){
      			nameArr[j-1]=newArr[j];
      		}
      	}
      	return nameArr;
      }

      public static Student [] insertStudent(Student []newArr,Student ele,int index){
      	Student []newArr1=new Student[newArr.length+1];
      	for (int i=0;i<newArr.length ;i++ ) {
			if (i<index) {
				newArr1[i]=newArr[i];
			}
			else if(i==index){
				newArr1[i]=ele;
				
			}
			else{
				newArr1[i+1]=newArr[i];
			}
		}
		return newArr1;
      }
	
}