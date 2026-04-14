public class StringPermutation {
    public static void printPermutations(String s) {
        helper("", s);
    }
    private static void helper(String prefix, String remaining) {
        int n = remaining.length();
        if (n == 0) {
            System.out.println(prefix);
        } else {
            for (int i = 0; i < n; i++) {
                String newPrefix = prefix + remaining.charAt(i);
                String newRemaining = remaining.substring(0, i) + remaining.substring(i + 1, n);
                helper(newPrefix, newRemaining);
            }
        }
    }
    public static void main(String[] args) {
        printPermutations("abc");
    }
}