package org.example;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import java.nio.charset.StandardCharsets;

/**
 * Класс для демонстрации сериализации/десериализации JSON
 * Исправлен с учетом замечаний SpotBugs
 */
public class Person {
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    
    @JsonIgnore
    private String password;
    
    // Конструктор по умолчанию
    public Person() {}
    
    // Конструктор с параметрами
    public Person(String firstName, String lastName, int age, String email, String password) {
        // Проверка на null для всех строковых параметров
        this.firstName = firstName != null ? firstName : "";
        this.lastName = lastName != null ? lastName : "";
        this.age = age;
        this.email = email != null ? email : "";
        this.password = password != null ? password : "";
    }
    
    @JsonProperty("full_name")
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    // Геттеры с защитой от null
    public String getFirstName() {
        return firstName != null ? firstName : "";
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName != null ? firstName : "";
    }
    
    public String getLastName() {
        return lastName != null ? lastName : "";
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName != null ? lastName : "";
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        if (age >= 0 && age <= 150) { // Валидация возраста
            this.age = age;
        } else {
            this.age = 0;
        }
    }
    
    public String getEmail() {
        return email != null ? email : "";
    }
    
    public void setEmail(String email) {
        this.email = email != null ? email : "";
    }
    
    public String getPassword() {
        return password != null ? password : "";
    }
    
    public void setPassword(String password) {
        this.password = password != null ? password : "";
    }
    
    @Override
    public String toString() {
        return String.format("Person{firstName='%s', lastName='%s', age=%d, email='%s'}",
                getFirstName(), getLastName(), age, getEmail());
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age &&
                Objects.equals(getFirstName(), person.getFirstName()) &&
                Objects.equals(getLastName(), person.getLastName()) &&
                Objects.equals(getEmail(), person.getEmail());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(getFirstName(), getLastName(), age, getEmail());
    }
}