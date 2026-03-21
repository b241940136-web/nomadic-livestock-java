public class Camel extends Livestock implements WorkRole {

    public Camel(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Builna!");
    }

    @Override
    public String performTask() {
        return "Temee goviin teevert hereglegdene.";
    }
}