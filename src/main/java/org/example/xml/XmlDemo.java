package org.example.xml;

import org.example.generated.xml.OrderDocument;

public class XmlDemo {
    public static void run () {
        OrderDocument orderDocument = XmlOrderFactory.create();

        String pathName = XmlSerializer.serialize(orderDocument);
        OrderDocument deserializeOrderDocument = XmlDeserializer.deserialize(pathName);

        System.out.println(deserializeOrderDocument);
    }
}
