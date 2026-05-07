package org.example;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.xmlbeans.XmlException;
import org.example.generated.json.*;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, XmlException {
        makeJSON();
    }

    public static void makeJSON() throws IOException, XmlException {
        Author author = new Author("Нил", "Айзек", "Азимов", "-");
        Person person = new Person("Айзек", "Азимов", "-");
        Book book = new Book("Конец вечности", 100.0, "Конец вечности",
                "1970", "", "Эксмо", "210-42", 100L, 100L,
                400L, "90", person);
        Cashier cashier = new Cashier("Petrov", "Ivan", "Petrovich");
        Client client = new Client("Petrov", "Ivan", "Petrovich", "fdfd@mail.com", "120334324234");
        Order order = new Order(1L, 40.0, book);

        ToJson.makeJSON(order);
        ToXml.makeXml();
    }

}