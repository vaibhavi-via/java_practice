import java.util.Scanner;//Take scanner class for taing input from user

public class IF_LOOP {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);//created scanner object
        //taking age input
        System.out.println("Enter age:");
        int age = sc.nextInt();
        
         //taking marks input
        System.out.println("enter marks:");
        int marks = sc.nextInt();
            
        //taking income input
        System.out.println("enter income:");
        int income = sc.nextInt();

        if(age >= 18 && marks >= 75 && income < 300000)
        {
            System.out.println("you are eligible for the scolarship");
        
    
        }else
        {
            System.out.println("you are not eligible for the scolarship");
    
        }
        sc.close();//close the scanner
    }
}