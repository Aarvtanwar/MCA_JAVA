public class AutoboxingUnboxing {
    public static void main(String[] args) {
        int a = 10;

        Integer boxed = a; // Autoboxing
        int unboxed = boxed; // Unboxing

        System.out.println("Autoboxed: " + boxed);
        System.out.println("Unboxed: " + unboxed);
    }
}

