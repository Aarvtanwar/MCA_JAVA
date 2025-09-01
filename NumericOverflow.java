public class NumericOverflow {
    public static void main(String[] args) {
        int max = Integer.MAX_VALUE;
        int overflow = max + 1;

        System.out.println("Max int: " + max);
        System.out.println("After overflow: " + overflow);
    }
}
