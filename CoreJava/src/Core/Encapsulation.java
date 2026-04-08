package Core;


class UserData{
	int id;
	String name;
	long contact;
	String address;
	
	public UserData() {
		
	}
	public UserData(int id, String name, long contact, String address) {
		super();
		this.id= id;
		this.name=name;
		this.contact=contact;
		this.address=address;
	}
	public String getName()      //method
	{
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact=contact;
	}
	public String getaddress() {
		return address;
	}
	public void setaddress(String address) {
		this.address= address;
	}
	public int getid() {
		return id;
	}
	public void setid(int id) {
		this.id=id;
	}
	
	//@override
	public String toString() {
		return "UserData[id= " +id+ ",name=" +name+ ",contact=" +contact+ ",address="+address+"]";
				}
	
	
}

public class Encapsulation {
 public static void main(String[] args) {
	UserData u1= new UserData();
	u1.setid(1);
	u1.setName("nikta");
	u1.setContact(997589621);
	u1.setaddress("ahmedabad");
	
	
	
	System.out.println(u1.getid());
	System.out.println(u1.getName());
	System.out.println(u1.getContact());
	System.out.println(u1.getaddress());
	System.out.println(u1);
		
	UserData u2=new UserData(2, "payal", 2827272, "modasa");
	System.out.println(u2);
	
}
}
