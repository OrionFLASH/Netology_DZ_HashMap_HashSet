#!/bin/bash

# Скрипт для компиляции и запуска проекта сервиса доставки

echo "Компиляция проекта..."

# Создание директории для скомпилированных классов
mkdir -p build/classes

# Компиляция Java файлов
javac -d build/classes src/main/java/com/delivery/*.java

if [ $? -eq 0 ]; then
    echo "Компиляция успешна!"
    echo "Запуск программы..."
    echo "================================"
    
    # Запуск программы
    java -cp build/classes com.delivery.DeliveryService
else
    echo "Ошибка компиляции!"
    exit 1
fi

