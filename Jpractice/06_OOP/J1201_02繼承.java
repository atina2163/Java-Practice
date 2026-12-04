package Jpractice.OOP;

public class J1201_02繼承 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Fulltime f1=new Fulltime();
		f1.name="Doris";
		f1.make();
	}

}


class Barista1{//建立一個父類別
	String name;
	
	void make() {//建立一個做咖啡的方法
		System.out.println(name+"正在做咖啡");		
	}
			
}
class Fulltime extends Barista1{//建立一個子類別繼承父類別	
	
}	
	