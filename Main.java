public class Main {
    public static void main(String[] args) {
        Horse horse = new Horse("Bayn", 5);
        Sheep sheep = new Sheep("Chuluun", 2);
        Camel camel = new Camel("Temvr", 7);
        Goat goat = new Goat("Tsagaan", 3);

        Herd herd = new Herd();
        herd.addLivestock(horse);
        herd.addLivestock(sheep);
        herd.addLivestock(camel);
        herd.addLivestock(goat);

        System.out.println("=== Herd daily routine ===");
        herd.dailyRoutine();

        System.out.println("=== Overloading demo ===");
        horse.makeSound(10);
        goat.makeSound(7);
        sheep.graze("Ovs");

        System.out.println();
        System.out.println("=== Polymorphism with array ===");
        Livestock[] livestockArray = {horse, sheep, camel, goat};

        for (Livestock animal : livestockArray) {
            animal.graze();
        }
    }
}