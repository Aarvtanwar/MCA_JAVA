public class NumberConversion {
    public static void main(String[] args) {
        int num = 42;

        String binary = Integer.toBinaryString(num);
        String hex = Integer.toHexString(num);

        System.out.println("Binary: " + binary);
        System.out.println("Hex: " + hex);
    }
}
