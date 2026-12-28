import java.util.Scanner;
class Perfect {
    int n, sum = 0;
    public static void main(String[] args)
    {
        int n, sum = 0;
        System.out.print("Enter your number :- " );
        Scanner r = new Scanner(System.in);
        n = r.nextInt();

        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum = sum + i;
            }

        }
        if (n == sum) {
            System.out.print("Perfect Number");

        }
        else
            System.out.print("Not Perfect Number");

    }
}
