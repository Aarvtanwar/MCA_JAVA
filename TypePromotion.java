public class TypePromotion {
    public static void main(String[] args) {
        byte a = 40;
        byte b = 50;
        byte c = 100;

        int result = a * b / c; // byte promoted to int

        System.out.println("Result: " + result);
    }
}
