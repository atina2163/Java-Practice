package Jpractice.OOP;

public class J1130_04自訂類別及方法 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Squ r1=new Squ(); //自訂的Square類別宣告r1打造新Square類別
		r1.width=20;
		r1.height=20;
//		r1.getPeri(20,20);
//		r1.calArea(20,20);
		r1.getPeri();
		r1.calArea();

		System.out.println("width="+r1.width);
		System.out.println("height="+r1.height);
		System.out.println("area="+r1.area);
		System.out.println("Peri="+r1.peri);
	}

}
	//自訂類別(要放在main的框框外)
	class Squ{ //建立一個正方形類別
	int width; //建立整數屬性的寬度變數
	int height;//建立整數屬性的高度變數
	int peri;
	int area;


	//自訂計算周長的方法
	void getPeri(){
	peri=(height+width)*2;
//	int getPeri(int w,int h){
//		height=h;
//		width=w;
//		
//	return peri=(height+width)*2;
	
	}
	
	//自訂計算面積的方法
	void calArea(){
	area=height*width;
	}
	
	
}	