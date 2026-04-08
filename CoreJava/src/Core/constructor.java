package Core;


class User{
	int id;
	String name;
	double value;
	User(){
		System.out.println("This is default constructor");
			}
	User(int i){
		System.out.println("i=" +i);
	}
	User(int i,int j){
		System.out.println("i=" +i+ " j= "+j);
	}
	User(int id,String name,double value){
		this.id=id;
		System.out.println("id=" +id+ "  name=" +name+ "  value=" +value);
	}
	
	public void showData() {
		System.out.println("id="+id+ "  name=" +name+ "  value=" +value);
	}
}
public class constructor {
	public static void main(String[] args) {
		User u=new User();
		User u1=new User(19);
		User u3=new User(1, 2);
		User u4=new User(1, "Nikita", 19);
		u4.showData();
	}

}
