package Jpractice.OOP;

public class J1130_03基礎類別 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Square r1=new Square(); //自訂的Square類別宣告r1打造新Square類別
		r1.width=20;
		r1.height=20;
		System.out.println("width="+r1.width);
		System.out.println("height="+r1.height);
	}

}
		//自訂類別(要放在main的框框外)
		class Square{ //建立一個正方形類別
		int width; //建立整數屬性的寬度變數
		int height;//建立整數屬性的高度變數
		}