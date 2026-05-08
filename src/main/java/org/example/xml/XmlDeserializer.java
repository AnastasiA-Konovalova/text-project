package org.example.xml;

import org.example.generated.xml.OrderDocument;

import java.io.File;

public class XmlDeserializer {
    public static OrderDocument deserialize(String pathName) {
        File file = new File(pathName);
        OrderDocument orderDocument = null;
        try {
            System.out.println("\nДесериализация XML");
            orderDocument = OrderDocument.Factory.parse(file);
        } catch (Exception e) {
            System.out.println("Ошибка во время десериализации json");
            e.printStackTrace();
        }

        return orderDocument;
    }
}
