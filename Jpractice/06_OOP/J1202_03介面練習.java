package Jpractice.OOP;

public class J1202_03介面練習 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Agent a1=new Agent("小安",5);

		//System.out.println(a1.name+"的薪水為: "+a1.salary());
		System.out.println(a1.name+"的薪水為: ");
		a1.salary();
	}

}
interface Hiring{ //招募人員介面
	int base=25000; //底薪的變數,繼承後為常數
//	int salary();  //介面的薪水方法
	void salary();
}
class Agent implements Hiring{ //Agent實作Hiring介面
	String name; //房仲姓名
	int kpi=5000;	//業績獎金
	int num; //成交次數
	
	Agent(String name,int num){ //建構子
	this.name=name;
	this.num=num;
	}
	
	@Override
//	public int salary(){
//		return (base+(kpi*num));
	public void salary(){
	int money;
	money=(base+(kpi*num));
	System.out.println(money);	
	
	}

}