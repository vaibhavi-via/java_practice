interface Attendence {
    public static final int totaldays = 220;
    abstract void practical();
    abstract void classes();

}

class Dept implements Attendence{
    public void practical()
    {
        System.out.println("practical are bunk every month");
    }
    public void classes(){
        System.out.println("classes are very boring");
    }
}
    class Check_Attendence {
    public static void main(String args[])
    {
        Dept d = new Dept();
        d.practical();
        d.classes();
    }
}
