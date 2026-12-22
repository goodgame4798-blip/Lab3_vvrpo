 package com.example.sneakers;

 /**
  * 
  * Базовый класс, представляющий кроссовки. Содержит название, стоимость, тип и производителя
  */
 public class Sneakers
 {
    private final String name;
    private final double cost;
    private final String type;
    private final Producer producer;

    /**
     * 
     * Внутренний приватный класс, описывающий производителя 
     */
    private static class Producer
    {
        private final String name;
        private final String country;

        /**
         * 
         * @param name Название производителя
         * @param country Страна производителя
        */
        Producer(String name, String country)
        {
            this.name = name;
            this.country = country;
        }

        String getName() {return name;}
        String getCountry() {return country;}

        @Override
        public String toString()
        {
            return name + " (" + country + ")";
        }
    }

    /**
     * 
     * @param name Название модели
     * @param cost Стоимость модели
     * @param producerName Название производителя
     * @param country Страна производителя
     */
    public Sneakers(String name, double cost, String producerName, String country)
    {
        this.name = name;
        this.cost = cost;
        this.type = getType();
        this.producer = new Producer(producerName, country);
    }
    
    /**
     * 
     * @return Название модели
     */
    public String getName() {return name;}

    /**
     * 
     * @return Стоимость модели
     */
    public double getCost() {return cost;}

    /**
     * 
     * @return Тип кроссовок
     */
    public String getType() {return type;}

    /**
     * 
     * @return Название производителя
     */
    public String getProducerName() {return producer.getName();}

    /**
     * 
     * @return Страна производителя
     */
    public String getProducerCountry() {return producer.getCountry();}

    @Override
    public String toString()
    {
        return String.format("%s | тип: %s | стоимость: %.2f | производитель: %s", name, getType(), cost, producer);
    }
 }