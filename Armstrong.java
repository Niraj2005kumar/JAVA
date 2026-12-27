import java.util.Scanner;
class Armstrong {
    public static void main(String[] args) {
        int n, arm = 0, rem, c;
        System.out.print("enter your number :- ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        c = n;

        while (n > 0) {
            rem = n % 10;
            arm = (rem * rem * rem) + arm;
            n = n / 10;
        }
        if (c == arm) {
            System.out.print("Armstrong Number");

        } else {
            System.out.print("Not Armstrong Number");
        }
    }
}
