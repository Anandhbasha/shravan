public class Oops {
    public static void main(String[] args) {
        Car c = new Car();
        c.carColor = "Grey";
        System.out.println(c.carColor);
        c.Brake();

    }

}
class Car{
    int carMilage = 20;
    int carnoofAirbags = 6;
    String CarName = "Swift";
    String carColor = "red";

    void Acc(){
        System.out.println("Car Moves");
    }
    void Brake(){
        System.out.println("Car Stops");
    }
}