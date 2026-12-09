import java.util.Scanner;

public class perfectNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter the num:");
        int num = sc.nextInt(), sum = 1;

        if (num < 0)
            System.out.println(num + " isn't perfect number");


        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                    sum += i + num / i;
                    if (i * i == num)
                        sum -= i;
                }

                if (sum > num)
                    break;
            }

        if (num == sum)
            System.out.println(num + " is perfect number");
        else
            System.out.println(num + " isn't perfect number");

    }
}