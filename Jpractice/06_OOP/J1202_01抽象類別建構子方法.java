package Jpractice.OOP;

public class J1202_01抽象類別建構子方法 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CManager m1=new CManager("黃曉玉",32000,3000,5000);
		CManager m2=new CManager("副店長",30000,3000,3000);
		CFulltime f1=new CFulltime("Doris",30000,3000);
		CFulltime f2=new CFulltime("小飛",30000,2500);
//		m1.salary();
//		m2.salary();
//		f1.salary();
//		f2.salary();
		System.out.println("管理者 "+m1.name+" 的薪水為 "+m1.salary());
		System.out.println("管理者 "+m2.name+" 的薪水為 "+m2.salary());
		System.out.println("正職人員 "+f1.name+" 的薪水為 "+f1.salary());
		System.out.println("正職人員 "+f2.name+" 的薪水為 "+f2.salary());
	}

}


abstract class CEmployee{ //建立一個員工的抽象類別
protected String name;//建立姓名屬性
protected int base;	//底薪屬性
protected int kpi;	//績效獎金

	public abstract int salary(); //建立一個薪水的抽象方法

}	

class CManager extends CEmployee{ //CManager繼承抽象類別
private int bonus; //建立店長獎勵

	CManager(String name,int base,int kpi,int bonus){ //建立建構子
	//super(name); //呼叫父類別的建構子
	this.name=name;
	this.base=base;
	this.kpi=kpi;
	this.bonus=bonus;
	}
	
	@Override
	public int salary(){ //實作CManager的薪水方法
	return(base+kpi+bonus);
	
	}
}	



class CFulltime extends CEmployee{ //CFulltime繼承抽象類別

	public CFulltime(String name,int base,int kpi){ //建立建構子
		this.name=name;
		this.base=base;
		this.kpi=kpi;
	}
	
	@Override
	public int salary(){ //建立薪水實作
	return(base+kpi);
	
	}
}