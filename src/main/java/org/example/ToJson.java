package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.example.generated.json.Book;
import org.example.generated.json.Order;
import org.example.generated.json.Person;

import java.io.File;
import java.io.IOException;

public class ToJson {

    public static void makeJSON(Order order) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File("data/orders/order.json");
        file.getParentFile().mkdirs();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        mapper.writeValue(file, order);
        System.out.println(file.getAbsolutePath());


        Order readOrder = mapper.readValue(file, Order.class);
        System.out.println("\n?=== Десериализация ===");

        Book readBook = readOrder.getBook();
        System.out.println("Book Name: " + readBook.getName());
        System.out.println("Book Price: " + readBook.getUniquePrice());

        Person readAuthor = readBook.getAuthor();
        System.out.println("Author: " + readAuthor.getFirstName() + " " +
                readAuthor.getMiddleName() + " " + readAuthor.getLastName());
    }

}
