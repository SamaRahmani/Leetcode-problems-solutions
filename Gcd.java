public class Gcd {
    public static void main(String[] args){
        int a = 48;
        int b = 18;
        int gcd = findGCD(a, b);
        System.out.println("GCD of " + a + " and " + b + " is: " + gcd);
    }

    public static int findGCD(int a , int b ){
        if ( b==0){
            return a;

        }
        return findGCD(b,a%b);
    }
}
