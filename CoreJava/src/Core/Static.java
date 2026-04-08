package Core;

import java.util.concurrent.ForkJoinPool.ManagedBlocker;

class Student{
	//static {
		//System.out.println("static block");
	//}
	
	int Roll_num;
	String Name;
	double per;
	static String col_name="TOPS";      //static variable
	
	Student(int Roll_num,String Name,double per){
		this.Roll_num=Roll_num;
		this.Name= Name;
		this.per=per;
	}
	
	public void showStudentInfo() {
		System.out.println("Roll_num=" +Roll_num+ " Name=" +Name+ "  per=" +per);
		
	}
	public static void run() {         //static method
		System.out.println("run static in student class");
	}	
}


public class Static {
	//static {
		//System.out.println("Static block in main method");
	//}
	public static void main(String[] args) {
	
		Student s1=new Student(1,"Nikita",80);
		s1.showStudentInfo();
		Student s2=new Student(2,"Payal",70);
		s2.showStudentInfo();
		Student s3=new Student(3,"Jaysir",70);
		s3.showStudentInfo();
		Student s4=new Student(4,"abc",60);
		s4.showStudentInfo();
		Student s5=new Student(5,"xyz",60);
		s5.showStudentInfo();
		
	}
}
