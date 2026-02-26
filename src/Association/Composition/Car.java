package Association.Composition;
class Engine{
    void start(){
        System.out.println("Engine starts!");
    }
}
public class Car {
    private Engine engine;
    Car(){
        engine = new Engine();
    }
    void drive(){
        engine.start();
        engine.start();
        System.out.println("Car is Moving");
    }
    public static void main(String[] args){
        Car car = new Car();
        car.drive();
    }
}
