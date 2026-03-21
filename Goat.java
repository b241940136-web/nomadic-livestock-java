public class Goat extends Livestock implements WorkRole {

    public Goat(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Mee!");
    }

    @Override
    public String performTask() {
        return "Ymaa suu, nooluuriin zoriulaltaar mallagdana.";
    }

    public void makeSound(int volume) {
        System.out.println(name + ": Mee! Duunii tuvshin = " + volume);
    }
}
