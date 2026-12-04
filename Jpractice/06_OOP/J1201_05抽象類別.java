package Jpractice.OOP;

public class J1201_05抽象類別 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Latte m1=new Latte();
		ChaiLatte m2=new ChaiLatte();
		m1.makeCoffee();
		m2.makeCoffee();
	}

}




abstract class Coffee{ //建立一個抽象類別
	 abstract void makeCoffee();//建立抽象方法
	
}

class Latte extends Coffee{ //建立子類別繼承抽象類別
	@Override
	public void makeCoffee() {//實作抽象方法 子類別可以擴大權限,但不能縮小
		System.out.println("製作拿鐵咖啡");
	}
}

class ChaiLatte extends Coffee{
	@Override
	public void makeCoffee() {
		System.out.println("製作柴拿鐵");
	}
}
		
		
	