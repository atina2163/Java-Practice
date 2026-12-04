package Jpractice.OOP;

public class J1203_03介面的預設方法練習 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C1 c1= new C1();
		c1.show();
		C2.show();//因為是靜態方法,所以用類別名稱呼叫
		System.out.println("這是C2的類別物件 "+C2.num);
	}

}

interface Test{
	default void show() {
		System.out.println("這是介面的預設方法");
	}
}

class C1 implements Test{
//	因為繼承的Test介面有寫預設方法,所以C1不需要再寫一次
}

class C2{
	static int num=100;
	public static void show() {
		System.out.println("這是C2的靜態方法");
	}
}