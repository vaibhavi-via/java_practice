interface Salary
{
     abstract void basic_sal(); 
}

class Employee  implements Salary{
    String name = "vaibhavi";
    int age = 30 ;
    void display()
    {
        System.out.println("name is = " + name);
        System.out.println("age is = " + age);

    }
    public void basic_sal()
    {
        System.out.println("salary is decent");
    }

    public static void main(String args[])
    {
        Employee e = new Employee();
        e.basic_sal();
        e.display();
    }
}

