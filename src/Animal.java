abstract class Animal {
    //Normal or Concrete Methods
    //Abstract Methods
    void eat(){
        System.out.println("Animals eat some food!");
    }
    //this method cannot have body
    //It will be incremented in the child classes
    abstract void run();
    //if an abstract class has only abstract methods
    //if it has even 1 normal method
}
class Cat extends Animal {
    @Override
    void run() {
        System.out.println("Cat runs very fast");
    }
}
class Cheetah  extends Animal {
    @Override
    void run(){
        System.out.println("Cheetah runs very fast");
    }
}
class Demo2{
    public static void main(String[] args){
        Cat cat= new Cat();
        Cheetah cheetah = new Cheetah();
        cat.eat();
        cat.run();
        cheetah.eat();
        cheetah.run();
    }
}