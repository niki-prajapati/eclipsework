package Core;



abstract class RBI{
	abstract public void SA();   //abstract method
	abstract public void PL();
	public void call() {
		System.out.println("call default in abstract RBI class");
	}
	public static void repoRate() {
		System.out.println("repoRate +-4%");
	}
}
class sbi extends RBI{

	@Override
	public void SA() {
			// TODO Auto-generated method stub
		System.out.println("SBI SA :5%");
		
	}

	@Override
	public void PL() {
		// TODO Auto-generated method stub
		System.out.println("SBI PL :6%");
		
	}
	
}
class java extends RBI{

	@Override
	public void SA() {
		// TODO Auto-generated method stub
		System.out.println("java SA: 6%");
		
	}

	@Override
	public void PL() {
		// TODO Auto-generated method stub
		System.out.println("java PL: 9%");
		
	}
	
}
	
public class Abstraction {
	public static void main(String[] args) {
		sbi s= new sbi();
		s.SA();
		s.PL();
		s.call();
		sbi.repoRate();
		java j=new java();
		j.SA();
		j.PL();
		java.repoRate();
	}
	

}
