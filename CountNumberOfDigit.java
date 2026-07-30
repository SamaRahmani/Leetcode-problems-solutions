public class CountNumberOfDigit {
    public static void main (String[] args) {
        int n = 12345;
        String str = Integer.toString(n);
        int count = str.length();
        System.out.println("Number of digits in " + n + " is: " + count);
    }
}
