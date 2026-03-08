class College {
    public void data()
    {
        System.out.println("College data");
    }
}
class Department extends College {
    public void data()
    {
        System.out.println("Department data");
    }

 
    public static void main(String args[])
    {
        College c = new Department();
        c.data();
    }
}