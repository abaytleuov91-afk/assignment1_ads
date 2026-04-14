public class BinaryDecimal {
    public static int bin2dec(String s) {
        int len = s.length();
        if (len == 0) return 0;
        int firstDigit = Character.getNumericValue(s.charAt(0));
        return firstDigit * (int) Math.pow(2, len - 1) + bin2dec(s.substring(1));
    }
    public static void main(String[] args) {
        System.out.println("1010 to dec: " + bin2dec("1010"));
    }
}