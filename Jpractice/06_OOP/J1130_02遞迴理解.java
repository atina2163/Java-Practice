package Jpractice.OOP;

public class J1130_02遞迴理解 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//主方法:輸入要帶入的值
		System.out.println("3!="+f(3));
		System.out.println("4!="+f(4));
	}
		//自訂方法:輸入公式
		static int f(int n) {
		if(n==1) {	//設立遞迴跳出的條件
			return n;
		}else {
			return n=n*f(n-1); //當你要使用遞迴時，必須在方法內再次呼叫自己的方法名稱
		}
		
}
}