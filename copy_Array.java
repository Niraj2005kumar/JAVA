import java.util.Scanner;
class copy_Array {
    public static void main(String[] args) {
        int a[] = new int[5];
        int b[] = new int[5];
        System.out.print("Enter your number:- ");
        Scanner r = new Scanner(System.in);
        for (int i = 0; i < 5; i++)           
        {
            a[i] = r.nextInt();
        }
        System.out.print("First Arrya Element");
        for (int i = 0; i < 5; i++)  
        {
            System.out.print(a[i] + " ");
        }
        System.out.print("\nSecond your number:- ");

        for (int i = 0; i < 5; i++)
            
        {
            b[i] = a[i];
            System.out.print(b[i] + " ");
        }

    }
}
