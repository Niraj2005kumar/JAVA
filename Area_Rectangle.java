import java.util.Scanner;
class Area_Rectangle {
 
    public static void main(String[] args) {
        int length;
        int breath;
        int Area;
        System.out.print("enter length of recangle :- ");
        Scanner r = new Scanner(System.in);
        length = r.nextInt();
        System.out.print("Enter your breath of rectanhle :- ");
        Scanner s = new Scanner(System.in);
        breath = s.nextInt();
        Area = length * breath;
        System.out.print("Area of rectangle is :- " + Area);

        
    }
}
