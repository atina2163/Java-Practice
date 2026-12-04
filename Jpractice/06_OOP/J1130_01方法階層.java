package Jpractice.OOP;

public class J1130_01方法階層 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//主方法:輸入要帶入的值
		System.out.println("3!="+f(3));
		System.out.println("4!="+f(4));
	}
		//自訂方法:輸入公式
		static int f(int n){ 
			int sum=1;
			for(int i=1;i<=n;i++) {
				sum*=i;
		}return sum;
}
}