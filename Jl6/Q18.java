interface A {
    default void show() {
        System.out.println("Default method in A");
    }
}

interface B {
    default void show() {
        System.out.println("Default method in B");
    }
}

class C implements A, B {
    @Override
    public void show() {
        A.super.show(); // Resolve conflict by calling A's method
        B.super.show(); // Or B's, or provide a new implementation
        System.out.println("Custom implementation in C");
    }
}

public class Q18 {
    public static void main(String[] args) {
        C c = new C();
        c.show();
    }
}