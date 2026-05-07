package org.example;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SerializablePerson {
    public static void main(String[] args) {
        try{
            PersonInfo personInfo = new PersonInfo("Alice", "Li", 30);

            FileOutputStream fileOutputStream = new FileOutputStream("person.ser");
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);

            objectOutputStream.writeObject(personInfo);
            objectOutputStream.close();
            fileOutputStream.close();

            System.out.println("Сериализовано в person.ser");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
