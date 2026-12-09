import java.util.Scanner;

public class armStrongNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("""
                    The menu:
                    0. Exit. 
                    1. Max Germain primes in range.""");
        System.out.println("enter number: ");
        int number = sc.nextInt();

        for (int i = 1; i<= number; i++){
            int num = i;
            int sum = 0;

            int digits = String.valueOf(num).length();

            while (num > 0){
            int ind = num % 10;
            sum += (int)Math.pow(ind, digits);
            num /= 10;
            }

            if (sum == i)
                System.out.println(i + " is a Armstrong number");


        }
    }
}