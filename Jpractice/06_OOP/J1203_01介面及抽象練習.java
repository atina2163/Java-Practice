package Jpractice.OOP;

public class J1203_01介面及抽象練習 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FullTime1 f1=new FullTime1("小安");
		PartTime1 p1=new PartTime1("小美",80.5);
		f1.show();
		System.out.println("員工薪水 "+p1.salary()); //回傳方法要加() 例如:p1.salary()
		p1.show();
		System.out.println("員工薪水 "+f1.salary());
	}

}

interface Bonus{ //建立一個Bonus介面
int bonus=3000;
public int getBonus();
}


abstract class Employee{ //建立一個員工抽象類別
String name;

	Employee(String name){ //沒寫權限表示為default,子類別可存取,但不能寫成private
	this.name=name;
}
	public abstract double salary();//抽象方法
	
	public void show(){
	System.out.println("員工姓名 "+name);
	}

}


class FullTime1 extends Employee implements Bonus{ //正職員工

	FullTime1(String name){
	super(name);
//	抽象類別為父類別,他已經有name這個變數,所以子類別繼承後不需要再建立name
//	super(name) 就是呼叫父類別 Employee 的建構子，把姓名傳過去。
	}
	public int getBonus(){//實作介面方法
		return bonus;
	}
	@Override
	public double salary(){ //實作抽象方法	
//	*子類別不能降低父類別方法的存取權限。
//	例如父類別裡面的salary抽象方法權限為public,所以實作時權限也要public,不能改成private
	return (30000+bonus);
	}

}



class PartTime1 extends Employee{ //兼職員工
	//int hourS=200;	//時薪
	double hourN;	//時數
	
	public PartTime1(String name,double hourN){ //建構子
	super(name);
	//this.hourS=hourS;
	this.hourN=hourN;
	}
	@Override
	public double salary(){ //實作抽象方法
	return (200*hourN);
	}

}

//觀念				你這次學到的規則
//super(name)		呼叫父類別建構子
//@Override			子類別覆寫父類別的方法
//public		覆寫方法不能降低原本的存取權限 
//return		方法必須回傳符合宣告型態的資料

