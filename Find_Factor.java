import java.util.Scanner;
class Find_Factor {
    public static void main(String[] args) {
        int n;
        System.out.print("Enter any number :- ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.println(i + " ") ;
            }
        }
    }
    
}
