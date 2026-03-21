import java.util.ArrayList;
public class Herd {
    private ArrayList<Livestock> animals;
    public Herd() {
        animals = new ArrayList<>();
    }
    public void addLivestock(Livestock animal) {
        animals.add(animal);
    }
    public void dailyRoutine() {
        for (Livestock animal : animals) {
            animal.makeSound();

            if (animal instanceof WorkRole) {
                WorkRole worker = (WorkRole) animal;
                System.out.println(worker.performTask());
            }
            animal.graze();
            System.out.println();
        }
    }
}