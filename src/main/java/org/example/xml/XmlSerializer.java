package org.example.xml;

import org.apache.xmlbeans.XmlOptions;
import org.example.generated.xml.OrderDocument;

import java.io.File;

public class XmlSerializer {

    public static String serialize(OrderDocument orderDocument) {
        XmlOptions options = new XmlOptions();
        options.setSavePrettyPrint();
        options.setSavePrettyPrintIndent(4);
        options.setSaveSuggestedPrefixes(
                java.util.Collections.singletonMap("", "http://example.com/person")
        );

        File directory = new File("data/xml");
        if (!directory.exists()) {
            System.out.println(directory.getAbsolutePath());
            directory.mkdirs();
        }

        String pathName = "data/xml/order.xml";
        File file = new File(pathName);
        try {
            orderDocument.save(file);
        } catch (Exception e) {
            System.out.println("Ошибка во время сериализации json");
            e.printStackTrace();
        }

        return pathName;
    }
}
