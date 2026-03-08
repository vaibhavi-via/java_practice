package models;

public class Model{
    public String name ;
    public int age ;

    public Student(String name , int age)
    {
        this.name = name;
        this.age = age;
    }

    public void showInfo()
    {
        System.out.println(name + " is" + age + "years old.");
    }
}