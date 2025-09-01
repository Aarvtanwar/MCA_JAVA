public class LongToFloatCheck {
    public static void main(String[] args) {
        long largeValue = 9223372036854775807L; // Long.MAX_VALUE
        float f = (float) largeValue;

        System.out.println("Original long: " + largeValue);
        System.out.println("Converted float: " + f);
        System.out.println("Can be stored accurately? " + (largeValue == (long) f));
    }
}
