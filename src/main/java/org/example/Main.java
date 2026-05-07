package org.example;

import org.apache.xmlbeans.XmlException;
import org.example.generated.json.*;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, XmlException {
        makeJSON();
    }

    public static void makeJSON() throws IOException, XmlException {
        Person person = new Person("Айзек", "Азимов", "-");
        Book book = new Book("Конец вечности", 100.0, "Конец вечности",
                "1970", "", "Эксмо", "210-42", 100L, 100L,
                400L, "90", person);
        Order order = new Order(1L, 40.0, book);

        ToJson.makeJSON(order);
        ToXml.makeXml();
    }
}