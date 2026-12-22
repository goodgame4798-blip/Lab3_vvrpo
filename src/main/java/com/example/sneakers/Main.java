package com.example.sneakers;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 
 * Консольное приложение для демонстарции работы иерархии классов
 */
public class Main
{
    public static void main(String[] args)
    {
        /**
         * Создание 10 объектов
         */
        List<Sneakers> sneakers = List.of(
            new FootballSneakers("Adidas Predator", 120, "Adidas", "Germany"),
            new FootballSneakers("Nike Mercurial", 150, "Nike", "USA"),
            new FootballSneakers("Puma Future", 110, "Puma", "Germany"),
            new BasketballSneakers("Nike Air Jordan", 200, "Nike", "USA"),
            new BasketballSneakers("Adidas Harden", 140, "Adidas", "Germany"),
            new BasketballSneakers("Under Armour Curry", 160, "Under Armout", "USA"),
            new RunningSneakers("Asics Gel", 130, "Asics", "Japan"),
            new RunningSneakers("Brooks Ghost", 125, "Brooks", "USA"),
            new RunningSneakers("Saucony Ride", 115, "Saucony", "USA"),
            new TennisSneakers("Wilson Rush", 135, "Wilson", "USA"),
            new RunningSneakers("Babolat Jet", 145, "Babolat", "France")
        );

        System.out.println("Список кроссовок:");
        sneakers.forEach(System.out::println);

        /**
         * Подсчёт и вывод количества производителей
         */
        long producersCount = sneakers.stream()
            .map(Sneakers::getProducerName)
            .distinct()
            .count();
        System.out.println("Количество производителей: " + producersCount);

        /**
         * Подсчёт и вывод средней стоимости кроссовок по производителям
         */
        System.out.println("Средняя стоимость по производителям:");
        Map<String, Double> avgByProducer = sneakers.stream()
            .collect(Collectors.groupingBy(
                Sneakers::getProducerName,
                Collectors.averagingDouble(Sneakers::getCost)
            ));
        avgByProducer.forEach((p, avg) -> System.out.printf("%-15s : %.2f%n", p, avg));

        /**
         * Подсчёт и вывод средней стоимости по типам кроссовок
         */
        System.out.println("Средняя стоимость по типам:");
        Map<String, Double> avgByType = sneakers.stream()
            .collect(Collectors.groupingBy(
                Sneakers::getType,
                Collectors.averagingDouble(Sneakers::getCost)
            ));
        avgByType.forEach((t, avg) -> System.out.printf("%-15s :: %.2f%n", t, avg));

        /**
         * Пример вывода информации по одному из унаследованных классов
         */
        System.out.println("Теннисные кроссовки:");
        sneakers.stream()
            .filter(s -> s instanceof TennisSneakers)
            .forEach(System.out::println);
    }
}