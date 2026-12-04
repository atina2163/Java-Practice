package Jpractice.OOP;
import java.util.Scanner;
public class J1204_02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scn=new Scanner(System.in);
		
		while(true) {
			System.out.println("請選擇你想要應徵的職位:");
			System.out.println("1. 正職人員 2. 兼職人員 3.離開選單");
			int ans=Integer.parseInt(scn.nextLine());
			if(ans==1) {
				Fulltime2612042 f1=new Fulltime2612042();
				Employee2612042 e1;
				e1=f1;
				System.out.println("正職人員一天的薪水為: "+e1.salary(230, 8));
				System.out.println("-----------------------");
			}else if(ans==2){
				PartTime2612042 p1=new PartTime2612042();
				Employee2612042 e1;
				e1=p1;
				System.out.println("兼職人員一天的薪水為: "+e1.salary(200, 8));
				System.out.println("-----------------------");
			}else if(ans==3){
				break;
			}
			else {
				System.out.println("輸入錯誤,請重新輸入!");
				System.out.println("-----------------------");
			}
		}
		scn.close();
	}

	
	
}
abstract class Employee2612042{
	abstract double salary(double x,double y);
}


class Fulltime2612042 extends Employee2612042{
	@Override 
	public double salary(double x,double y) {
		return ((x*y)+500);
	}
}

class PartTime2612042 extends Employee2612042{
	@Override
	public double salary(double x,double y) {
		return (x*y);
	}
}