

// Abstract class definition
abstract class Parent {
    // Abstract method (no body)
    public abstract void message();
}

// First subclass
class FirstSubclass extends Parent {
    @Override
    public void message() {
        System.out.println("This is first subclass");
    }
}

// Second subclass
class SecondSubclass extends Parent {
    @Override
    public void message() {
        System.out.println("This is second subclass");
    }
}





public class P25AbstractClass {
	public static void main(String[] args) {
        // Create objects of subclasses
        Parent obj1 = new FirstSubclass();
        Parent obj2 = new SecondSubclass();

        // Call the overridden methods
        obj1.message();
        obj2.message();
    }
}




