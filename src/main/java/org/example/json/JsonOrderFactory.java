package org.example.json;

import org.example.generated.json.*;

import java.time.Instant;
import java.util.Date;
import java.util.List;

public class JsonOrderFactory {

    public static Order create() {
        Author author = new Author("Aizek", "Aizek", "Azimov", "-");
        Book book = new Book();
        book.setTitle("I`m robot");
        book.setBookPrice(300.0);
        book.setDescription("Description");
        book.setPublishDate("1970");
        book.setAuthor(author);
        book.setPublisher("Line");
        book.setSeries("123-3");
        book.setIsbn("324-234-5-435");
        book.setPages(300L);
        book.setPrintRun(3000L);
        book.setWight(200.0);
        book.setCoverType(Book.CoverType.HARD);

        Cashier cashier = new Cashier();
        cashier.setFirstName("Ivan");
        cashier.setLastName("Ivanov");
        cashier.setMiddleName("Ivanovich");

        Client client = new Client();
        client.setEmail("email@mail.ru");
        client.setFirstName("Ivan");
        client.setLastName("Petrov");
        client.setPhone("214324234");
        client.setMiddleName("Nikolaevich");

        OrderItem orderItems = new OrderItem();
        orderItems.setBook(book);
        orderItems.setPrice(300.0);
        orderItems.setQuantity(200L);

        Order order = new Order();
        order.setOrderId(5L);
        order.setCashier(cashier);
        order.setClient(client);
        order.setOrderDate(Date.from(Instant.now()));
        order.setItems(List.of(orderItems));
        order.setTotalAmount(5.0);

        return order;
    }
}
