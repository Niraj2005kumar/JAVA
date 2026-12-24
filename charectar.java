import java.util.Scanner;
class charectar {
    public static void main(String[] args) {
        char ch1 , ch2;
        System.out.print("Enter first number :- ");
        Scanner r = new Scanner(System.in);
        ch1 = r.next().charAt(0);

        if (ch1 >= 'A' && ch1 <= 'Z')
            
        {
            ch2 = Character.toLowerCase(ch1);
            System.out.print("lowercase of " + ch2);

        }
        else {
            ch2 = Character.toUpperCase(ch1);
            System.out.print("uppercase of " + ch2);
        }

    }
    
}
