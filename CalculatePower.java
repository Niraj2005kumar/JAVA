import java.util.Scanner;

class CalculatePower {
    public static void main(String[] args) {

        int n, p;
        Scanner r = new Scanner(System.in);

        System.out.print("Enter the number : ");
        n = r.nextInt();
        System.out.print("Enter the power : ");
        p = r.nextInt();

        int result = 1;
        for (int i = 1; i <= p; i++) {
            result *= n;
        }

        System.out.println("Result : " + result);
        r.close();
    }
}
