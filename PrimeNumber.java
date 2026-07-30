public class PrimeNumber {
    public static void main(String[]args){
        int num = 7;
         if (num <= 1) {
            System.out.println(num + " is not a prime number");
            return;
        }

        boolean isPrime = true;
        for(int i = 2; i * i <= num; i++){
            if(num % i == 0){
                isPrime = false;
                break;

    } 
    
    }
    System.out.println(isPrime ? num + " is  a prime number" : num + " is not a prime number");
    
}
}
