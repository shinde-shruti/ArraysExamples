//Array creation
import java.util.Arrays;
class ArrayCreation{
	public static void main(String[] args) {
		int arr []=new int [5];
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		arr[4]=50;
		//int [][] arr={10,20,30,40,50};
      System.out.println(Arrays.toString(arr));
       System.out.println(arr);

       //Example 2 2d Array
       byte [][] a=new byte [2][3];
       a[0][0]=10;
       a[0][1]=20;
       a[0][2]=30;
       a[1][0]=40;
       a[1][1]=50;
       a[1][2]=60;
       //byte [][] a={{10,20,30},{40,50,60}};
       System.out.println(a);
       System.out.println(Arrays.deepToString(a));
       //example 3 2d array 
       char [][]ch=new char [2][];
       ch[0]=new char[2];
       ch[1]=new char[3];
       ch[0][0]='a';
       ch[0][1]='b';
       ch[1][0]='c';
       ch[1][1]='d';
       ch[1][2]='e';
       //char [][]ch={{'a','b'},{'c','d','e'}};
       System.out.println(ch);
       System.out.println(Arrays.deepToString(ch));
       
       //Example 4 3d Array
       short [][][] aa=new short[2][1][2];
       aa[0][0][0]=10;
       aa[0][0][1]=20;
       aa[1][0][0]=30;
       aa[1][0][1]=40;
       //short [][][]aa={{{10,20},{30,40}}};
       System.out.println(aa);
       System.out.println(Arrays.deepToString(aa));

       //Example 5 3d Array

       int [][][] bb=new int [2][][];
       bb[0]=new int [2][3];
       bb[1]=new int [1][5];
       bb[0][0][0]=1;
       bb[0][0][1]=2;
       bb[0][0][2]=3;
       bb[0][1][0]=4;
       bb[0][1][1]=5;
       bb[0][1][2]=6;
       bb[1][0][0]=7;
       bb[1][0][1]=8;
       bb[1][0][2]=9;
       bb[1][0][3]=10;
       bb[1][0][4]=11;
        int [][][] bbb={{{1,2,3},{4,5,6},{7,8,9,10,11}}};
        System.out.println(bb);
       System.out.println(Arrays.deepToString(bb));

       //Example 6 3d Array
       int [][][] cc=new int [1][3][2];
       cc[0][0][0]=10;
       cc[0][0][1]=20;
       cc[0][1][0]=30;
       cc[0][1][1]=40;
       cc[0][2][0]=50;
       cc[0][2][1]=60;
        System.out.println(cc);
       System.out.println(Arrays.deepToString(cc));
       //int [][][] cc={{{10,20},{30,40},{50,60}}};

       //Example 7 3d Array creation 
       int [][][] dd=new int [2][][];
       dd[0]=new int [2][];
       dd[0][0]=new int [2];
       dd[0][1]=new int [1];
       dd[1]=new int [3][];
       dd[1][0]=new int [2];
       dd[1][1]=new int [2];
       dd[1][2]=new int [1];
       //initialization
       dd[0][0][0]=1;
       dd[0][0][1]=2;
       dd[0][1][0]=3;
       dd[1][0][0]=4;
       dd[1][0][1]=5;
       dd[1][1][0]=6;
       dd[1][1][1]=7;
       dd[1][2][0]=8;
       System.out.println(dd);
       System.out.println(Arrays.deepToString(dd));
       //int [][][] dd={{{1,2},{3},{4,5},{6,7},{8}}};





	}
}