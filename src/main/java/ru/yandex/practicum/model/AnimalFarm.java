package ru.yandex.practicum.model;

import constants.Animal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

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
                // valueOf(String name) принимает в качестве аргумента строку и возвращает константу перечисления. Внутри будет значение, которое равно аргументу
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

    public HashSet<String> uniqueNames() {
        HashSet<String> animalName = new HashSet<>();
       for(String pet : farmAnimals){
           String[] parts = pet.split(" ");
           try {
               String name = parts[1]; // Тут возможно исключение из-за этого помещаем в блок try-catch-finally
               animalName.add(name);
           } catch (ArrayIndexOutOfBoundsException exception){
               System.out.println("Please correct string "+ pet+". Incorrect input data.");
           }
       }
        return animalName;
    }

    public void addAnimal(Animal animal, String name){
        farmAnimals.add(animal.name()+" "+name.trim());
    }
    public void addAnimal(Animal animal){
        farmAnimals.add(animal.name()+" "+"N");
    }
    public void addAnimal(String name){
        farmAnimals.add(NOT_DEFINED+" "+name);
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for(String pet:farmAnimals) {
            String[] parts = pet.split(" ");

            try {
                Animal animal = Animal.valueOf(parts[0].toUpperCase());
                sb.append(animal).append(" ");
                sb.append(parts[1]).append("\n");
            } catch (IllegalArgumentException exception) {
                System.out.println("Please correct string " + parts[0].toUpperCase() + ". Incorrect input data.");
            }

        }
        return sb.toString();
    }
}
