package ru.yandex.practicum.model;

import constants.Animal;

import java.util.ArrayList;
import java.util.HashMap;

import static constants.Animal.*;

public class AnimalFarm {
    private ArrayList<String> farmAnimals;

    public AnimalFarm(ArrayList<String> animals) {
        this.farmAnimals = new ArrayList<>(animals);
    }

    public HashMap<Animal, Integer> countedAnimals() {
        HashMap<Animal, Integer> farmAnimalMap = new HashMap<>();
        int horseCount = 0;
        int catCount = 0;
        int dogCount = 0;
        int cowCount = 0;
        for (String pet : farmAnimals) {
            String[] parts = pet.split(" ");

            try {
                Animal animal = Animal.valueOf(parts[0].toUpperCase()); // Тут возможно исключение из-за этого помещаем в блок try-catch-finally
                switch (animal) {
                    case HORSE:
                        horseCount++;
                        break;
                    case CAT:
                        catCount++;
                        break;
                    case DOG:
                        dogCount++;
                        break;
                    case COW:
                        cowCount++;
                        break;
                }
            } catch (IllegalArgumentException exception) {
                System.out.println("Please correct string " + parts[0].toUpperCase() + ". Incorrect input data.");
            } finally {
                farmAnimalMap.put(HORSE, horseCount);
                farmAnimalMap.put(CAT, catCount);
                farmAnimalMap.put(DOG, dogCount);
                farmAnimalMap.put(COW, cowCount);

            }
        }
        return farmAnimalMap;
    }

}
