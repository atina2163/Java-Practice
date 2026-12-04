package Jpractice.OOP;

public class J1204_01抽象類別實作多型練習題 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Fulltime261204 f1=new Fulltime261204();
		PartTime261204 p1=new PartTime261204();
		
		Employee261204 e1;
		e1=f1;
		System.out.println("正職人員一天8小時的薪水: "+e1.salary(230,8));
		e1=p1;
		System.out.println("兼職人員一天8小時的薪水: "+e1.salary(200,8));
		//一樣都是用e1.salary()去輸出,但結果不會一樣
	}

}

abstract class Employee261204{
	abstract double salary(double x,double y);
}


class Fulltime261204 extends Employee261204{
	@Override 
	public double salary(double x,double y) {
		return ((x*y)+500);
	}
}

class PartTime261204 extends Employee261204{
	@Override
	public double salary(double x,double y) {
		return (x*y);
	}
}