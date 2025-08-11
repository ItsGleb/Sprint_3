package ru.yandex.practicum.model;


import constants.Animal;

import java.util.ArrayList;
import java.util.HashSet;

import static constants.Animal.*;
import static constants.Animal.COW;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> animal = new ArrayList<>();
        animal.add("HORSE" + " " + "Плотва");
        animal.add("HORSE" + " " + "Огонек");
        animal.add("HORSE" + " " + "Плотва");
        animal.add("CAT" + " " + "Тиша");
        animal.add("CAT" + " " + "Фунтик");
        animal.add("CAT" + " " + "Бантик");
        animal.add("DOG" + " " + "Лизун");
        animal.add("DOG" + " " + "Рыжик");
        animal.add("DOG" + " " + "Тузик");
        animal.add("COW" + " " + "Мурка");
        animal.add("BULL" + " " + "Бурен");
        animal.add("BULL" + " ");
        AnimalFarm animalFarm = new AnimalFarm(animal);
        System.out.println(animalFarm.countedAnimals());
        HashSet<String> nameSet = new HashSet<>();
        System.out.println("hasSet table = "+animalFarm.uniqueNames());
        System.out.println(animalFarm.toString());
    }

}

