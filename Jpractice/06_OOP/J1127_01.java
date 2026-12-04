package Jpractice.OOP;
import java.util.Scanner;
public class J1127_01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//呼叫題目:輸入1+2+3+...+n的n值
		//選擇要計算1~n的[(1)奇數和(2)偶數和(3)總和]-設計為方法
		//以呼叫的方式執行(可輸入100做測試)

		//main方法:輸入要帶入的值 及輸出結果
		Scanner scn=new Scanner(System.in);
		System.out.print("輸入1+2+3+...+n的n值");
		int n,sum=0;
		char addchoice;
		n=scn.nextInt();//字元型態宣告
		System.out.println("選擇要計算1~"+n+"的(O)奇數和(E)偶數和(S)總和");
		System.out.print("請選擇");
		addchoice=scn.next().charAt(0);//對應字元型態

		switch(addchoice){
			case 'O':
				sum=odd(n);
				break;

			case 'E':
				sum=even(n);
				break;

			case 'S':
				sum=totalSum(n);
				break;

			default:
				System.out.print("選擇錯誤");
				break;
		}
		System.out.print("總和為:"+sum);
	}




		//自訂方法:輸入公式

		//奇數和
		public static int odd(int x){
		int i,total=0;
		for(i=1;i<=x;i++){
			if(i%2==1){
			total+=i;
			}
			
		}
		return total;
		}

		//偶數和
		public static int even(int y){
		int i,total=0;
		for(i=1;i<=y;i++){
			if(i%2==0){
			total+=i;
			}
			
		}
		return total;
		}



		//整數和
		public static int totalSum(int z){
//		int i,total=0;
//		for(i=1;i<=z;i++){
//			total+=i;
			return odd(z)+even(z);
		}
		//return total;
		
		//}
	}

