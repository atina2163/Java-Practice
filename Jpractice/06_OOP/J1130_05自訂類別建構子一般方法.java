package Jpractice.OOP;

public class J1130_05自訂類別建構子一般方法 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal a1=new Animal("小白");
		System.out.println(a1.name);
		a1.eat();
	}

}



	class Animal{ //自訂類別-父類別
		String name; //放入屬性
		
		
		Animal(String name){ //建構子(設定初始資料)
			this.name=name;//把傳進來的名字存進物件
		}
		
		void eat() { //一般方法(執行動物行為)
			System.out.println(name+"正在吃東西");
		}
		
		
		
		
	}