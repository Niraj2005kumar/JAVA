import java.util.Scanner;
class Reverse {
    public static void main(String[] args) {
        int n ,r;
        System.out.print("Enter your name :- ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        while (n > 0) {
            r=n%10;
            System.out.print(r);
            n= n/10;

        }

    }
}
