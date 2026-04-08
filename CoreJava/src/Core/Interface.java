package Core;

interface inter1{
	public void interface1method();
	
	public static void staticInter1() {
		System.out.println("static method in interface 1");
	}
	
}
interface inter2 extends inter1{
public void interface2method();
	
	public static void staticInter2() {
		System.out.println("static method in interface 2");
			
}
}
interface inter3{
	public void interface3method();
		
}
class interfaceDefination implements inter2,inter3 {

	@Override
	public void interface1method() {
		// TODO Auto-generated method stub
		System.out.println("interface 1");
		
	}

	@Override
	public void interface3method() {
		// TODO Auto-generated method stub
		System.out.println("interface 3");
		
	}

	@Override
	public void interface2method() {
		// TODO Auto-generated method stub
		System.out.println("interface 2");
		
	}
	
}



public class Interface {
	public static void main(String[] args) {
		interfaceDefination i= new interfaceDefination();
		i.interface1method();
		i.interface2method();
		i.interface3method();
		inter1.staticInter1();
		inter2.staticInter2();
		
	}
}
