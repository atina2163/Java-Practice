package Jpractice.OOP;

public class J1128_01傳值呼叫 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//主方法
		int a=13,b=17;
		System.out.println("傳值呼叫前\ta="+a+"\tb="+b);

		byVal(a,b); //呼叫端 會從自訂方法中取值

		System.out.println("傳值呼叫後\ta="+a+"\tb="+b);
	}
	//自訂方法
	static void byVal(int x,int y){ //這裡分別帶入a,b
	int t;//以變數t為暫存區 當作引數讓x,y跟a,b互換
	
	//這裡表示右邊的值,放入左邊的變數
	t=x; //x=13,然後將13帶給t 這裡t=13	
	x=y; //y=17,然後將17帶給x 這裡x=17
	y=t; //t=13,然後13帶給y,這裡y=13
	System.out.println("傳值呼叫中\tx="+x+"\ty="+y);
	}
}
