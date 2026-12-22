package com.example.sneakers;

/**
 * 
 * Класс, описывающий беговые кроссовки
 */
public class RunningSneakers extends Sneakers
{
    public RunningSneakers(String name, double cost, String producerName, String country)
    {
        super(name, cost, producerName, country);
    }

    @Override
    public String getType()
    {
        return "Беговые";
    }
}