import java.util.Scanner;

class Swap {
    public static void main(String[] args) {
        int a;
        int b;
        int temp;

        System.out.print("Enter first number :-");
        Scanner r = new Scanner(System.in);
        a = r.nextInt();
        System.out.print("Enter second number :- ");
        Scanner s = new Scanner(System.in);
        b = s.nextInt();

        System.out.println("Before swapping :- " + a + " " + b);

        temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping :- " + a + " " + b);
    }
}


// without using third variable

class swap {
    public static void main(String[] args) {
        int a;
        int b;
        System.out.print("Enter First number :- ");
        Scanner r = new Scanner(System.in);
        a = r.nextInt();
        System.out.print("Enter Second number :- ");
        Scanner s = new Scanner(System.in);
        b = s.nextInt();

        System.out.println("Before swapping :- " + a + " " + b);

        a = a+b;
        b= a-b;
        a = a-b;

        System.out.println("After swapping :- " + a + " " + b);
    }
}

