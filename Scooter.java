interface Vehicle{
    void run();
}
interface ElectricVehicle extends Vehicle{
    void charge();
}
 public class Scooter implements ElectricVehicle{
    public void run(){
        System.out.println("Scooter is running");
    }
    public void charge(){
        System.out.println("Scooter is charging");
    }
    public static void main(String []args)
    {
        Scooter s = new Scooter();
        s.run();
        s.charge();
    }
}

 


