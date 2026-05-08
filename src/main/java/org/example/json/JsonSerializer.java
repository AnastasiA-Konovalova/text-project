package org.example.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.example.generated.json.Order;

import java.io.File;

public class JsonSerializer {

    public static String serialize(Order order) {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

        File directory = new File("data/json");
        if (!directory.exists()) {
            directory.mkdirs();
        }
        String pathName = "data/json/order.json";
        File file = new File(pathName);
        try {
            objectMapper.writeValue(file, order);
        } catch (Exception e) {
            System.out.println("Ошибка во время сериализации json");
            e.printStackTrace();
        }

        return pathName;
    }
}
