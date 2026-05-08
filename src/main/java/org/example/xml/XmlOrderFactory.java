package org.example.xml;

import org.example.generated.xml.*;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;

public class XmlOrderFactory {

    public static OrderDocument create() {
        OrderDocument orderDocument = OrderDocument.Factory.newInstance();

        OrderType order = orderDocument.addNewOrder();
        order.setOrderId(BigInteger.valueOf(40));
        Calendar calendarOrder = Calendar.getInstance();
        calendarOrder.set(2026, Calendar.MAY, 8);
        order.setOrderDate(calendarOrder);
        order.setTotalAmount(BigDecimal.valueOf(10000));
        orderDocument.setOrder(order);

        ClientType client = ClientType.Factory.newInstance();
        client.setEmail("email@mail.ru");
        client.setFirstName("Ivan");
        client.setLastName("Petrov");
        client.setPhone("214324234");
        client.setMiddleName("Nikolaevich");
        order.setClient(client);

        AuthorType author = AuthorType.Factory.newInstance();
        author.setFirstName("Aizek");
        author.setLastName("Azimov");
        author.setMiddleName("-");

        BookType book = BookType.Factory.newInstance();
        book.setAuthor (author);
        book.setIsbn("987-6-457-12014-7");
        book.setDescription("Description");
        book.setBookPrice(BigDecimal.valueOf(3433));
        book.setCoverType(CoverType.HARD);
        book.setPages(BigInteger.valueOf(100));
        book.setPrintRun(BigInteger.valueOf(1970));
        Calendar bookCalendar = Calendar.getInstance();
        calendarOrder.set(2026, Calendar.MAY, 8);
        book.setPublishDate(bookCalendar);
        book.setPublisher("Эксмо");
        book.setSeries(String.valueOf(200-10));
        book.setTitle("I'm robot");
        book.setWeight(BigDecimal.valueOf(0.5));

        ItemsType items = order.addNewItems();

        ItemType item1 = items.addNewItem();
        item1.setBook(book);
        item1.setPrice(BigDecimal.valueOf(400));
        item1.setQuantity(BigInteger.valueOf(2000));

        ItemType item2 = items.addNewItem();
        item2.setBook(book);
        item2.setPrice(BigDecimal.valueOf(422));
        item2.setQuantity(BigInteger.valueOf(23435));

        CashierType cashier = CashierType.Factory.newInstance();
        cashier.setFirstName("Petr");
        cashier.setLastName("Ivanov");
        cashier.setMiddleName("Romanovich");
        order.setCashier(cashier);

        return orderDocument;
    }
}
