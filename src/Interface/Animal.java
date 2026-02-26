package Interface;

public interface Animal {
    /* Interface are completely abstract & cannot have a body
    They are implemented in the respective child classes
     */
    void sound();
        void run();
    }
class Cat implements Animal {
    @Override
    public void sound() {
        System.out.println("cat meow");
    }

    @Override
    public void run() {
        System.out.println("Cats run fast");
    }
}
class Dog implements Animal{
    @Override
    public void sound(){
        System.out.println("Dogs Bark.");
    }
@Override
    public void run(){
        System.out.println("Dog run fast.");
}
}
class Demo{
    public static void main(String[]args){
        Cat cat = new Cat();
        Dog dog = new Dog();
        cat.run();
        cat.sound();
        dog.run();
        dog.sound();
    }
}
