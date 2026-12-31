import java.util.Scanner;
class Sum_Array {
    public static void main(String[] args) {
        int a[] = new int[5] ; int sum=0;
        System.out.print("Enter elements Array : - ");
        Scanner r = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            a[i] = r.nextInt();

        }
        System.out.print("Array element");
        for(int i =0; i<5 ; i++)

        {
            System.out.print(a[i] + " ");
            sum = a[i] + sum;

        }
        System.out.print("\n Addation of Array element" + sum );

    }  
}
