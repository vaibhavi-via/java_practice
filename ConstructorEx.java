 
 public class ConstructorEx{
    public static void main(String[] args)
    {
        Student s1 = new Student(2 ,"vaibhavi");
        s1.display();

         Student s2 = new Student();
        s2.display();
    }

}
 

  class Student {
    int rollno ;
    String name; 

  Student(){
    name = "unknown";
    rollno = 0;
    System.out.println("default constructor called");
}
Student(int r , String n)
{
    rollno = r ;
    name = n;
    System.out.println("parameterised constructor called");
}
void display()
{
    System.out.println("name : " + name + "rollno :" + rollno);
}
 }

 