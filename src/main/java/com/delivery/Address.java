package com.delivery;

import java.util.Objects;

/**
 * Класс Address представляет адрес доставки, состоящий из страны и города.
 * Реализует методы equals() и hashCode() для корректной работы в качестве ключа в HashMap.
 * 
 * @author Developer
 * @version 1.0
 */
public class Address {
    
    /** Название страны */
    private final String country;
    
    /** Название города */
    private final String city;
    
    /**
     * Конструктор для создания адреса доставки.
     * 
     * @param country название страны
     * @param city название города
     */
    public Address(String country, String city) {
        this.country = country;
        this.city = city;
    }
    
    /**
     * Возвращает название страны.
     * 
     * @return название страны
     */
    public String getCountry() {
        return country;
    }
    
    /**
     * Возвращает название города.
     * 
     * @return название города
     */
    public String getCity() {
        return city;
    }
    
    /**
     * Переопределение метода equals для сравнения адресов.
     * Два адреса считаются равными, если у них одинаковые страна и город.
     * 
     * @param obj объект для сравнения
     * @return true если адреса равны, false в противном случае
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Address address = (Address) obj;
        return Objects.equals(country, address.country) && 
               Objects.equals(city, address.city);
    }
    
    /**
     * Переопределение метода hashCode для корректной работы в HashMap.
     * Хеш-код вычисляется на основе полей country и city.
     * 
     * @return хеш-код объекта
     */
    @Override
    public int hashCode() {
        return Objects.hash(country, city);
    }
    
    /**
     * Переопределение метода toString для удобного вывода адреса.
     * 
     * @return строковое представление адреса
     */
    @Override
    public String toString() {
        return country + ", " + city;
    }
}
