package com.example.sneakers;

/**
 * 
 * Класс, описывающий Теннисные кроссовки
 */
public class TennisSneakers extends Sneakers
{
    public TennisSneakers(String name, double cost, String producerName, String country)
    {
        super(name, cost, producerName, country);
    }

    @Override
    public String getType()
    {
        return "Теннисные";
    }
}