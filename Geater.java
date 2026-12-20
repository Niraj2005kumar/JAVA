import java.util.Scanner;

class Geater {
    public static void main(String[] args) {
        int a ;
        int b ;
        System.out.print("Enter Frist number : ");
        System.out.print("Enter Second number : ");
        Scanner r = new Scanner(System.in);
        
        a = r.nextInt();
        b = r.nextInt();
        if (a > b)
            
        {
            System.out.println("a is greater number");
        }
        else
        {
            System.out.println("b is a greater number ");
        }
    }
    
}
