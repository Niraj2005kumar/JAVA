import java.util.Scanner;
class Vote {
    public static void main(String[] args) {
        Scanner r = new Scanner(System.in);
        int age;
        System.out.println("Enter your age :");
        age = r.nextInt();

        if (age >= 19) {
            System.out.println("You are eligible to vote");
        }
        else {
            System.out.println("You are not eligible to vote");
        }
    }
}
