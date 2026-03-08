//number guessing game geeting input from user
//using scanner class to get input from user
import java.util.*;
public class Game {
    public static void main(String args[])
    {
         Scanner sc = new Scanner(System.in);
         Random obj = new Random();
         int number = obj.nextInt(100);
         int guess = 0;
         while(guess != number)
         {
            System.out.println("guess the number between 1 and 99");
            guess = sc.nextInt();
            if(guess < number)
            {
                System.out.println("the number is greator then the target number");

            }
            else if(guess > number)
            {
                System.out.println("the number is less than the target number");
            }
            else
            {
                System.out.println("congratulations !!!!!!!! your guess is correct");
                break;
            }
         }
        
    }
    
}
