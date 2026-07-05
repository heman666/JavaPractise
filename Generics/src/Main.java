import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Animal> animalList= List.of(new Animal(), new Animal(), new Animal(), new Animal());
        new Main().printAnimalSounds(animalList);

        List<Dog> dogList = List.of(new Dog(), new Dog());
        List<Cat> catList = List.of(new Cat(), new Cat(), new Cat());
        new Main().printAnimalSounds(dogList); // Fails as dogList is not the same as animalList.
        new Main().printAnimalSounds2(dogList); // Works as we used wildcard -> ?.
        new Main().printAnimalSounds2(catList); // Works as we used wildcard -> ?.

    }

    public void printAnimalSounds(List<Animal> animalList){
        for( Animal animal: animalList){
            animal.sound();
        }
    }

    public void printAnimalSounds2(List<? extends Animal> animalList){
        for( Animal animal: animalList){
            animal.sound();
        }

        animalList.add(new Animal()); // Doesn't work as when ? wildcard is used then we'll be only able to read the data not write or make any changes.
    }

    public void printAnimalSounds3(List<? super Animal> animalList){
        // When we use super, then we'll be able to write data but not read.
        for( Animal animal: animalList){
            animal.sound();
        }

        animalList.add(new Animal()); // Doesn't work as when ? wildcard is used then we'll be only able to read the data not write or make any changes.
    }

    public <T extends Animal> void printAnimalSounds4(List<T> animalList){
        for(Animal animal: animalList){
            animal.sound();
        }

        T animal1 = animalList.get(0);
        animalList.add(animal1);
    }
}