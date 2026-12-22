import java.util.Scanner;
class Factorial {
    public static void main(String[] args) {
        int n;
        System.out.print("enter the number :");
        Scanner r = new Scanner(System.in);
        n = r.nextInt();
        int fact = 1;
        for (int i = 1; i <= n; i++) 
        {
            
            fact = fact * i;

        }
        System.out.print("Factorial of " + n + " is : " + fact);

    }
}
