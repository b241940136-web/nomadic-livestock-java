public class Sheep extends Livestock {

    public Sheep(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Mai!");
    }
}