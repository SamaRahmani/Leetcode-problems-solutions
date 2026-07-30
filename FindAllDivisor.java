public class FindAllDivisor {
    public static void main(String[] args) {
        int number = 12; // Example number
        for ( int i = 1;i<=number/2 ; i++){
            if ( number % i == 0){
                System.out.println(i);
            }


        }
        System.out.println(number);
        }
    
    
}
