package Jpractice.OOP;

public class J1201_04空的建構子 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Barista3 b1 = new Barista3();
		Barista3 b2 = new Barista3("Doris");
		System.out.println(b2.name);
		System.out.println(b1.name);
	}

}

class Barista3 {
	 String name;
	// 無參數建構子
	    public Barista3() {
	        name = "尚未設定";
	       // System.out.println(name);
	    }
	 // 有參數建構子
	    public Barista3(String n) {
	        name = n;
	        //System.out.println(name);
	    }
}