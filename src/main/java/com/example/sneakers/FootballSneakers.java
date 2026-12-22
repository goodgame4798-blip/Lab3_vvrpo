package com.example.sneakers;

/**
 * 
 * Класс, описывающий футбольные кроссовки
 */
public class FootballSneakers extends Sneakers
{
    public FootballSneakers(String name, double cost, String producerName, String country)
    {
        super(name, cost, producerName, country);
    }

    @Override
    public String getType()
    {
        return "Футбольные";
    }
}