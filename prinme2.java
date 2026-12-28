import java.util.Scanner;
class prinme2 {
    public static void main(String[] args) {
        int n;
        int n2;
        int j , i;
        System.out.print("Enter Your 1st Number :-");
        Scanner r = new Scanner(System.in);
        n = r.nextInt();
        System.out.print("Enter Your 1st Number :-");
        Scanner s = new Scanner(System.in);
        n2 = s.nextInt();

        for ( i = n; i <= n2; i++) {
            for(j = 2; j<=i; j++)
            {
                if (i % j == 0)
                    break;
            }
            if (i==j)
                System.out.print(j);

        }

    }

}
