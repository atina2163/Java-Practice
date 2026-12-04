package Jpractice.OOP;

public class J1203_02介面繼承原理 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Synesso s1=new Synesso();
		Tom100 t1=new Tom100();
		System.out.println("以下為兩台咖啡機的差異 :\n");
		s1.make();
		s1.clean();
		s1.water();
		System.out.println("=================");
		t1.make();
		t1.clean();
		t1.water();
	}

}

interface MakeCoffee2{ //咖啡最低可出杯數
	public static final int OutputN=50; //最低出杯數50
	public void make();
}

interface Clean2{	//清潔介面
	void clean();
}

interface WaterBox{ //水箱容量
	void water();
}

interface Matchine extends MakeCoffee2,Clean2,WaterBox{
	
}

class Synesso implements MakeCoffee2,Clean2,WaterBox{ //實作介面
	@Override
	public void make() {
		System.out.println("Synesso保證最低出杯數="+ (OutputN*2));
	}
	@Override
	public void clean() {
		System.out.println("清潔請加清潔粉");
	}
	@Override
	public void water() {
		System.out.println("水箱容量為5公升!");
	}
	
}

class Tom100 implements Matchine{
	@Override
	public void make() {
		System.out.println("Tom100最低出杯數="+ OutputN);
	}
	@Override
	public void clean() {
		System.out.println("出杯低於10杯可不用加清潔粉");
	}
	@Override
	public void water() {
		System.out.println("水箱容量為2公升!");
	}
}