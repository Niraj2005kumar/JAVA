import java.util.Scanner;

class length
{
    public static void main(String[] args) {
        int a[] = new int[5];
        System.out.print("Enter your number :- ");
        Scanner r = new Scanner(System.in);
        for (int i = 0; i<=5; i++) // 5 ke place pr hum a.length bhi likh sakte hai 
        {
            a[i] = r.nextInt(); // input Array
        }
        System.out.print("Array element");

        for (int i = 0; i<=5; i++)
        {
            System.out.print(a[i] + " ");
        }
        System.out.print("Array length"+ 5);
    }
}