package org.example;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Утилитный класс для работы с JSON
 */
public class JsonUtils {
    private static final Logger logger = LogManager.getLogger(JsonUtils.class);
    private static final ObjectMapper objectMapper = JsonMapper.builder()
            .findAndAddModules()
            .enable(SerializationFeature.INDENT_OUTPUT)
            .build();
    
    private JsonUtils() {
        // Приватный конструктор для предотвращения создания экземпляров
        throw new UnsupportedOperationException("Utility class");
    }
    
    /**
     * Сериализация объекта в JSON строку
     */
    public static String toJson(Object object) {
        if (object == null) {
            logger.warn("Попытка сериализации null объекта");
            return "null";
        }
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            logger.error("Ошибка сериализации в JSON", e);
            return "null";
        }
    }
    
    /**
     * Десериализация JSON строки в объект
     */
    public static <T> T fromJson(String json, Class<T> clazz) {
        if (json == null || json.trim().isEmpty()) {
            logger.warn("Попытка десериализации пустой JSON строки");
            return null;
        }
        if (clazz == null) {
            logger.error("Класс для десериализации не может быть null");
            return null;
        }
        try {
            return objectMapper.readValue(json, clazz);
        } catch (JsonProcessingException e) {
            logger.error("Ошибка десериализации JSON", e);
            return null;
        }
    }
    
    /**
     * Сериализация объекта в JSON файл
     */
    public static void toJsonFile(Object object, String filePath) {
        if (object == null) {
            logger.warn("Попытка записи null объекта в файл");
            return;
        }
        if (filePath == null || filePath.trim().isEmpty()) {
            logger.error("Путь к файлу не может быть пустым");
            return;
        }
        try {
            Path path = Paths.get(filePath);
            // Создание родительских директорий если нужно
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            objectMapper.writeValue(path.toFile(), object);
            logger.info("Объект сохранен в файл: {}", filePath);
        } catch (IOException e) {
            logger.error("Ошибка записи JSON в файл: {}", filePath, e);
        }
    }
    
    /**
     * Десериализация JSON файла в объект
     */
    public static <T> T fromJsonFile(String filePath, Class<T> clazz) {
        if (filePath == null || filePath.trim().isEmpty()) {
            logger.error("Путь к файлу не может быть пустым");
            return null;
        }
        if (clazz == null) {
            logger.error("Класс для десериализации не может быть null");
            return null;
        }
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                logger.error("Файл не существует: {}", filePath);
                return null;
            }
            return objectMapper.readValue(file, clazz);
        } catch (IOException e) {
            logger.error("Ошибка чтения JSON из файла: {}", filePath, e);
            return null;
        }
    }
    
    /**
     * Конвертация объекта в Map
     */
    public static Map<String, Object> toMap(Object object) {
        if (object == null) {
            logger.warn("Попытка конвертации null объекта в Map");
            return Map.of();
        }
        try {
            return objectMapper.convertValue(object, new TypeReference<Map<String, Object>>() {});
        } catch (IllegalArgumentException e) {
            logger.error("Ошибка конвертации в Map", e);
            return Map.of();
        }
    }
    
    /**
     * Создание JSON объекта
     */
    public static ObjectNode createJsonNode() {
        return objectMapper.createObjectNode();
    }
    
    /**
     * Сериализация списка объектов
     */
    public static String listToJson(List<?> list) {
        if (list == null) {
            logger.warn("Попытка сериализации null списка");
            return "[]";
        }
        try {
            return objectMapper.writeValueAsString(list);
        } catch (JsonProcessingException e) {
            logger.error("Ошибка сериализации списка в JSON", e);
            return "[]";
        }
    }
    
    /**
     * Десериализация JSON в список объектов
     */
    public static <T> List<T> jsonToList(String json, Class<T> clazz) {
        if (json == null || json.trim().isEmpty()) {
            logger.warn("Попытка десериализации пустой JSON строки в список");
            return new ArrayList<>();
        }
        if (clazz == null) {
            logger.error("Класс для десериализации не может быть null");
            return new ArrayList<>();
        }
        try {
            return objectMapper.readValue(json, 
                objectMapper.getTypeFactory().constructCollectionType(List.class, clazz));
        } catch (JsonProcessingException e) {
            logger.error("Ошибка десериализации JSON в список", e);
            return new ArrayList<>();
        }
    }
}