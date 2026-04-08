package Core;
import java.util.ArrayList;
import java.util.List;

class Laptop {
	int ram;
	String model;
	int storage;

	Laptop(int ram, String model, int storage) {
		this.ram = ram;
		this.model = model;
		this.storage = storage;
	}

	@Override
	public String toString() {
		return "Laptop [ram=" + ram + ", model=" + model + ", storage=" + storage + "]";
	}

}

public class ListPractical {
	public static void main(String[] args) {
		Laptop l1 = new Laptop(100, "Mac", 256);
		Laptop l2 = new Laptop(200, "dell", 512);
		Laptop l3 = new Laptop(300, "lenovo", 1024);
		Laptop l4 = new Laptop(400, "hp", 2048);
		Laptop l5 = new Laptop(500, "asus", 128);

		List<Laptop> laptopList = new ArrayList<Laptop>();
		laptopList.add(l1);
		laptopList.add(l2);
		laptopList.add(l3);
		laptopList.add(l4);
		laptopList.add(l5);

		System.out.println(laptopList);
		for (Laptop l : laptopList) {
			System.out.println(l);
		}

	}

}
