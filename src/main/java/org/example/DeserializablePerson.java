package org.example;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DeserializablePerson {
    public static void main(String[] args) {
        try {
            FileInputStream fileInputStream = new FileInputStream("person.ser");
            ObjectInputStream in = new ObjectInputStream(fileInputStream);

            PersonInfo personInfo = (PersonInfo) in.readObject();

            System.out.println("Name " + personInfo.getName());
            in.close();
            fileInputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
