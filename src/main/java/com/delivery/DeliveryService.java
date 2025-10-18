package com.delivery;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * Сервис услуг доставки товаров по миру.
 * Позволяет рассчитывать стоимость доставки по различным адресам
 * и отслеживать общую сумму доставок и количество уникальных стран.
 * 
 * @author Developer
 * @version 1.0
 */
public class DeliveryService {
    
    /** Карта стоимости доставки 1 кг груза по адресам */
    private final Map<Address, Integer> costPerAddress;
    
    /** Множество уникальных стран, в которые были оформлены доставки */
    private final Set<String> uniqueCountries;
    
    /** Общая сумма всех доставок */
    private int totalCost;
    
    /** Сканер для ввода данных пользователем */
    private final Scanner scanner;
    
    /**
     * Конструктор сервиса доставки.
     * Инициализирует все необходимые коллекции и сканер.
     */
    public DeliveryService() {
        this.costPerAddress = new HashMap<>();
        this.uniqueCountries = new HashSet<>();
        this.totalCost = 0;
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Инициализирует карту адресов с ценами доставки.
     * Создает несколько адресов и устанавливает для них произвольные цены.
     */
    public void initializeAddresses() {
        // Создание адресов для различных городов
        Address moscow = new Address("Россия", "Москва");
        Address kazan = new Address("Россия", "Казань");
        Address spb = new Address("Россия", "Санкт-Петербург");
        Address berlin = new Address("Германия", "Берлин");
        Address paris = new Address("Франция", "Париж");
        Address london = new Address("Великобритания", "Лондон");
        Address tokyo = new Address("Япония", "Токио");
        Address newYork = new Address("США", "Нью-Йорк");
        
        // Установка цен доставки за 1 кг (в рублях)
        costPerAddress.put(moscow, 100);
        costPerAddress.put(kazan, 200);
        costPerAddress.put(spb, 150);
        costPerAddress.put(berlin, 500);
        costPerAddress.put(paris, 600);
        costPerAddress.put(london, 700);
        costPerAddress.put(tokyo, 800);
        costPerAddress.put(newYork, 900);
    }
    
    /**
     * Обрабатывает заказ доставки.
     * Запрашивает у пользователя данные заказа и рассчитывает стоимость доставки.
     * 
     * @return true если заказ был обработан, false если пользователь ввел "end"
     */
    public boolean processOrder() {
        System.out.println("\nЗаполнение нового заказа.");
        
        // Запрос страны
        System.out.print("Введите страну: ");
        String country = scanner.nextLine().trim();
        
        // Проверка на завершение ввода
        if ("end".equalsIgnoreCase(country)) {
            return false;
        }
        
        // Запрос города
        System.out.print("Введите город: ");
        String city = scanner.nextLine().trim();
        
        // Запрос веса
        System.out.print("Введите вес (кг): ");
        String weightInput = scanner.nextLine().trim();
        
        try {
            // Парсинг веса
            int weight = Integer.parseInt(weightInput);
            
            if (weight <= 0) {
                System.out.println("Вес должен быть положительным числом!");
                return true;
            }
            
            // Создание адреса для поиска
            Address orderAddress = new Address(country, city);
            
            // Поиск цены доставки в карте
            Integer costPerKg = costPerAddress.get(orderAddress);
            
            if (costPerKg == null) {
                // Адрес не найден в карте
                System.out.println("Доставки по этому адресу нет");
            } else {
                // Расчет стоимости доставки
                int deliveryCost = costPerKg * weight;
                totalCost += deliveryCost;
                
                // Добавление страны в множество уникальных стран
                uniqueCountries.add(country);
                
                // Вывод результата
                System.out.println("Стоимость доставки составит: " + deliveryCost + " руб.");
                System.out.println("Общая стоимость всех доставок: " + totalCost + " руб.");
                
                // Вывод информации о количестве уникальных стран (задание 2)
                System.out.println("Количество уникальных стран: " + uniqueCountries.size());
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите корректное число для веса!");
        }
        
        return true;
    }
    
    /**
     * Запускает основной цикл работы сервиса доставки.
     * Обрабатывает заказы до тех пор, пока пользователь не введет "end".
     */
    public void run() {
        System.out.println("=== Сервис доставки товаров ===");
        System.out.println("Для завершения введите 'end' в поле 'страна'");
        
        // Инициализация адресов с ценами
        initializeAddresses();
        
        // Основной цикл обработки заказов
        boolean continueProcessing = true;
        while (continueProcessing) {
            continueProcessing = processOrder();
        }
        
        // Вывод итоговой статистики
        System.out.println("\n=== Итоговая статистика ===");
        System.out.println("Общая стоимость всех доставок: " + totalCost + " руб.");
        System.out.println("Количество уникальных стран: " + uniqueCountries.size());
        System.out.println("Страны: " + String.join(", ", uniqueCountries));
        
        // Закрытие сканера
        scanner.close();
    }
    
    /**
     * Точка входа в программу.
     * 
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        DeliveryService service = new DeliveryService();
        service.run();
    }
}


