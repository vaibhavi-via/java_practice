 import java.util.Scanner;

public class Switch_case {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character (a/b/c): ");
        char ch = sc.next().charAt(0);

        switch (ch) {
            case 'a':
                System.out.println("You entered character A");
                break;

            case 'b':
                System.out.println("You entered character B");
                break;

            case 'c':
                System.out.println("You entered character C");
                break;

            default:
                System.out.println("Invalid character");
        }

        sc.close();
    }
}
