package Dispatch;
class Parent {
    void show() {
        System.out.println("Inside Parent's show()");
    }
}

class ChildA extends Parent {
    @Override
    void show() {
        System.out.println("Inside ChildA's show()");
    }
}

class ChildB extends Parent {
    @Override
    void show() {
        System.out.println("Inside ChildB's show()");
    }
}

public class MethodDispatch {
    public static void main(String[] args) {
        Parent obj; // Declare a Parent reference/variable

        // 1. Pointing to ChildA object
        obj = new ChildA();
        obj.show(); // Prints: Inside ChildA's show()

        // 2. Pointing to ChildB object
        obj = new ChildB();
        obj.show(); // Prints: Inside ChildB's show()
    }
}
