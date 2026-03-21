public class Horse extends Livestock implements WorkRole {

    public Horse(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Yntsgaana !");
    }

    @Override
    public String performTask() {
        return "Mori talbaid unalgad hereglegdene.";
    }

    public void makeSound(int volume) {
        System.out.println(name + ": Yntsgaana! Duuni tuvshin = " + volume);
    }
}
