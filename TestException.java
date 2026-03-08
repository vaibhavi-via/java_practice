class MyException extends Exception{}

 public class TestException {
    public static void main(String [] args)
    {
        try{
            throw new MyException();
        }
        catch(MyException e)
        {
            System.out.println("cought myexception");
        }
    }
}