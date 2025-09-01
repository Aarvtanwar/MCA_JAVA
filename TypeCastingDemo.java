public class TypeCastingDemo {
    public static void main(String[] args) {
        int i = 100;
        long l = i; // Implicit
        float f = l;

        double d = 123.456;
        int j = (int) d; // Explicit

        System.out.println("Implicit casting: int to long to float = " + f);
        System.out.println("Explicit casting: double to int = " + j);
    }
}

