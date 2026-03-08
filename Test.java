class Animal{
    void sound()
    {
        System.out.println("animal makes a sound");

    }
}
class Dog extends Animal{
    void sound()
    {
        System.out.println("dog barks");
    }
}
class Test{
    public static void main(String args[])
    {
        Animal a=new Dog();
        a.sound();
    }
}