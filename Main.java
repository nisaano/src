package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    // Создание логгера для класса
    private static final Logger logger = LogManager.getLogger(Main.class);
    
    public static void main(String[] args) {
        // Информационное сообщение
        logger.info("Приложение запущено");
        logger.debug("Режим отладки активирован");
        
        try {
            // Математические операции с логированием
            logger.info("Выполнение математических операций");
            
            int a = 10;
            int b = 5;
            logger.debug("Переменные инициализированы: a={}, b={}", a, b);
            
            int sum = a + b;
            int product = a * b;
            int difference = a - b;
            int quotient = a / b;
            
            logger.info("Результаты операций:");
            logger.info("Сумма: {} + {} = {}", a, b, sum);
            logger.info("Произведение: {} * {} = {}", a, b, product);
            logger.info("Разность: {} - {} = {}", a, b, difference);
            logger.info("Частное: {} / {} = {}", a, b, quotient);
            
            // Работа со строками
            logger.info("Работа со строками");
            String message = "Maven проект с логированием";
            logger.debug("Исходное сообщение: {}", message);
            
            String upperMessage = message.toUpperCase();
            String lowerMessage = message.toLowerCase();
            int length = message.length();
            
            logger.info("Сообщение в верхнем регистре: {}", upperMessage);
            logger.info("Сообщение в нижнем регистре: {}", lowerMessage);
            logger.info("Длина сообщения: {} символов", length);
            
            // Демонстрация разных уровней логирования
            logger.trace("Это trace сообщение (самый низкий уровень)");
            logger.debug("Это debug сообщение");
            logger.info("Это info сообщение");
            logger.warn("Это warning сообщение");
            
            // Искусственная ошибка для демонстрации
            try {
                int result = 10 / 0; // Деление на ноль
            } catch (ArithmeticException e) {
                logger.error("Ошибка: деление на ноль!", e);
            }
            
        } catch (Exception e) {
            logger.fatal("Критическая ошибка в приложении", e);
        }
        
        logger.info("Приложение завершено");
    }
}