package org.example;

import noNamespace.PersonType;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;

import java.io.File;
import java.io.IOException;


public class ToXml {

    public static void makeXml() throws IOException, XmlException {
        PersonType person = PersonType.Factory.newInstance();
        person.setFirstName("Alice");
        person.setLastName("Li");
        person.setMiddleName("-");

        XmlOptions options = new XmlOptions();
        options.setSavePrettyPrint();
        options.setSavePrettyPrintIndent(4);
        options.setSaveSuggestedPrefixes(java.util.Collections.singletonMap("", "http://example.com/person")
        );

        File file = new File("person.xml");
        person.save(file, options);
        String xmlString = person.xmlText(options);
        System.out.println(xmlString);

        System.out.println("\nДесериализация");
        PersonType personType = PersonType.Factory.parse(file);
        System.out.println(personType.getFirstName());
        System.out.println(personType.getLastName());
    }
}
