package org.example;

import org.apache.xmlbeans.XmlException;
import org.example.json.JsonDemo;
import org.example.xml.XmlDemo;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        JsonDemo.run();
        XmlDemo.run();
    }
}