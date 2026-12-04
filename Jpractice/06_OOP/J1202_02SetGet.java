package Jpractice.OOP;

public class J1202_02SetGet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//練習封裝特性
		Student s1=new Student();
		Student s2=new Student();
		s1.setName("Doris");
		s1.setAge(-1);
		s2.setName("LUlu");
		s2.setAge(30);
		System.out.println("社會大學名冊: "+s1.getName()+"，年齡:"+s1.getAge());
		System.out.println("社會大學名冊: "+s2.getName()+"，年齡:"+s2.getAge());
		UniversityStudent u1=new UniversityStudent();
		u1.setName("富二代小宇");
		u1.setAge(20);
		System.out.println("新生入學名單: "+u1.getName()+"，年齡:"+u1.getAge());
	}

}
 
class Student{ //建立一個Student父類別
	private String name;
	private int age;
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		if(age>0) {
		this.age=age;
		}else {
			System.out.println("年齡不能小於0,請該人員重新設定");
		}
		
	}
}


class UniversityStudent extends Student{
	//啥都不用寫,全靠繼承
}