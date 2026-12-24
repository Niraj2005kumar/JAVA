import java.util.Scanner;
class leap {
    public static void main(String[] args) {
        int year;
        System.out.print("Enter your year :- ");
        Scanner r = new Scanner(System.in);
        year = r.nextInt();

        if (year % 100 ==0 && year % 400 == 0|| year % 100!=0 && year % 4 == 0){
            System.out.println("Leap Year");
        }
        else{
            System.out.println("Not Leap Year");
        }
    }
    
}
