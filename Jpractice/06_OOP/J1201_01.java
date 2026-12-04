package Jpractice.OOP;

public class J1201_01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Barista b1=new Barista("Doris","拿鐵藝術","玫瑰鬱金香",5000);
		//Barista k1=new Barista(5000);
		Barista b2=new Barista("Sky","手沖","組合圖",3500);
		//Barista k2=new Barista(3500);
		Barista b3=new Barista("Opal","管理","天鵝",5500);
		//Barista k3=new Barista(5500);
		b1.make();
		b2.make();
		b3.make();
	}

}
	//自訂類別(屬性)
class Barista{
	String name;
	String skill;
	String picture;
	int kpi;
	//建構子 設定初始資料 把傳進來的代號存進物件
	Barista(String n,String s,String p){ //第一種寫法
//	Barista(String name,String skill,String picture){ //第二種寫法
	 name=n;
	 skill=s;	
	 picture=p;
//	 this.name=name;
//	 this.skill=skill;
//	 this.picture=picture;
	}
	Barista(int k){//建構子多載
	kpi = k;
	}
	Barista(String n, String s, String p, int k) {//將前面兩個建構子合起來
	    name = n;
	    skill = s;
	    picture = p;
	    kpi = k;
	}
	//自訂方法
	void make(){
	System.out.println(name+"的專長為"+skill+",");
	pic();
	kpi();
	}
	private void pic(){
		//System.out.println(name+"最喜歡的圖案為"+picture);
		System.out.println("最喜歡的圖案為"+picture+",");
		
	}
	private void kpi(){
		System.out.println("業績達標,拿到的KPI為:"+kpi+"元!\n");
	}
}	