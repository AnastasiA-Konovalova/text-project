package org.example.json;

import org.example.generated.json.Order;

public class JsonDemo {
    public static void run () {
        Order order = JsonOrderFactory.create();

        String pathName = JsonSerializer.serialize(order);
        Order deserializeOrder = JsonDeserializer.deserialize(pathName);

        System.out.println(deserializeOrder);
    }
}
