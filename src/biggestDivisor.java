import java.util.Scanner;

public class biggestDivisor {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter two numbers:");
        int num1 = sc.nextInt(), num2 = sc.nextInt(), d = 1, j;

        if (num1 > num2)
            j = num2 /2;
        else
            j = num1 /2;

        for (int i = 1; i <= j; i++)
            if ((num1 % i == 0) && (num2 % i == 0))
                if (d < i)
                    d = i;

        System.out.println("biggest divisor is " + d);





    }
}