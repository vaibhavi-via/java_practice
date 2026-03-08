class College{
    public void display1(){
        System.out.println("this is college attendence");
    }
}
class Library extends College{
    public void display2()
    {
        System.out.println("this is library attendece");
    }
}
class Practical extends College{
    public void display3()
    {
        System.out.println("this is pracical attendence");
    }
    public static void main(String []args)
    {
       Library l = new Library();
       l.display1();
       l.display2();
       Practical p = new Practical();
       p.display1();
       p.display3();

    }
}