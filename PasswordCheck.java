import java.util.Scanner;
class AuthenticationFailure extends Exception{
    AuthenticationFailure(String msg){
        super(msg);
    }
}
public class PasswordCheck
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        String correctPassword = "admin123";
        System.out.print("enter password");
        String userPassword = sc.nextLine();
        try{
            if(!userPassword.equals(correctPassword))
            {
                throw new AuthenticationFailure("Authentication failure");
            }
            System.out.println("Authentication successful");
        }
        catch(AuthenticationFailure e){
            System.out.println(e.getMessage());
        }
    }
}