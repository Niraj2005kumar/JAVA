import java.util.Scanner;
class Tax {
    public static void main(String[] args) {
        
        int inc;
        double tax;
        System.out.print("Enter your income :- ");
        Scanner r = new Scanner(System.in);
        inc = r.nextInt();
        if (inc<=10000)
        {
            System.out.print("Your tax is 0");

        }
        else if (inc>10000 && inc <=50000)
        {
            tax = inc*0.5/100;
           
            System.out.print("Your tax is " + tax);

        }
        else{
            tax = inc*0.8/100;
            System.out.print("Your tax is " + tax);
        }


    }
}