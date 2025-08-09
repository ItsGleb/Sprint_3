package ru.yandex.practicum.model;


import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> animal = new ArrayList<>();
        animal.add("HORSE" + " " + "Плотва");
        animal.add("HORSE" + " " + "Огонек");
        animal.add("HORSE" + " " + "Буян");
        animal.add("CAT" + " " + "Тиша");
        animal.add("CAT" + " " + "Фунтик");
        animal.add("CAT" + " " + "Бантик");
        animal.add("DOG" + " " + "Лизун");
        animal.add("DOG" + " " + "Рыжик");
        animal.add("DOG" + " " + "Тузик");
        animal.add("COW" + " " + "Мурка");
        animal.add("BULL" + " " + "Мурка");
        AnimalFarm animalFarm = new AnimalFarm(animal);
        System.out.println(animalFarm.countedAnimals());


    }
}
