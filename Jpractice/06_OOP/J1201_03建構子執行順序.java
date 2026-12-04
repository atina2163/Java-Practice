package Jpractice.OOP;

public class J1201_03建構子執行順序 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PartBarista p1=new PartBarista();
		p1.make2();
		
	}
}	
class HeadBarista{
	String name;
	public HeadBarista(){ //建構子
	System.out.println("主咖啡師建構子執行中....");
	name="Doris";
	}
	//private void make(){ //會無法呼叫
	protected void make(){ //一般方法
	System.out.println(name+"很喜歡拉花");
	}
}
class PartBarista extends HeadBarista{
	String name2;
	PartBarista(){
	System.out.println("副咖啡師建構子執行中....");
	name2="Yuri";
	}
	void make2(){ 
	System.out.println(name2+"正在學習");
	make();
	}
}