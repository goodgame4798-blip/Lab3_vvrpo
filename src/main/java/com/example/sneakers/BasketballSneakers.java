package com.example.sneakers;

/**
 * 
 * Класс, описывающий баскетбольные кроссовки
 */
public class BasketballSneakers extends Sneakers
{
    public BasketballSneakers(String name, double cost, String producerName, String country)
    {
        super(name, cost, producerName, country);
    }

    @Override
    public String getType()
    {
        return "Баскетбольные";
    }
}