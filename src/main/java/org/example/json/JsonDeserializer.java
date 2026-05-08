package org.example.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.generated.json.Order;

import java.io.File;

public class JsonDeserializer {
    public static Order deserialize(String pathName) {
        ObjectMapper objectMapper = new ObjectMapper();

        File file = new File(pathName);
        Order deserializeOrder = null;
        try {
            System.out.println("=== Десериализация json ===");
            deserializeOrder = objectMapper.readValue(file, Order.class);
        } catch (Exception e) {
            System.out.println("Ошибка во время десериализации json");
            e.printStackTrace();
        }

        return deserializeOrder;
    }
}
