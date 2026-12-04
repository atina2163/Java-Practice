package Jpractice.OOP;

public class J1128_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//主方法:輸入要帶入的值
		//方法多載overload 兩個一樣名稱的方法
		//定義變數
		int sum1,i=1,j=3;
		float sum2,x=2.2f,y=4.4f,z=6.6f;
		
		//定義方法名稱
		sum1=add(i,j);//兩個方法名稱都是add
		sum2=add(x,y,z);

		//輸入
		System.out.println(sum1);
		System.out.printf("%d%n",sum1);
		System.out.println(sum2);
		System.out.printf("%.2f%n",sum2);
	}

		//自訂方法:輸入公式

		//對應主方法中int的值
		public static int add(int a,int b){
			return a+b;
	}	

		//對應主方法中double的值
		public static float add(float a,float b,float c){
			return a+b+c;
	}	
	

}
