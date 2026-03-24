package br.com.erudio.MockitoBook;

import br.com.erudio.dto.BookCreateDTO;
import br.com.erudio.dto.BookDTO;
import br.com.erudio.model.Book;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MockBook {

    public final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public BookCreateDTO mockBookCreate(Long id) {
        BookCreateDTO book = new BookCreateDTO();
        book.setId(id);
        book.setAuthor("Clarisse Lispector");
        book.setLaunch_date(new Date());
        book.setPrice(75.00);
        book.setTitle("A Hora da Estrela");

        return book;
    }

    public Book mockBook(Long id) {
        Book book = new Book();
        book.setId(id);
        book.setAuthor("Machado de Assis");
        book.setLaunch_date(new Date());
        book.setPrice(85.00);
        book.setTitle("Dom Casmurro");

        return book;
    }

    public BookDTO mockBookDTO(Long id) {
        BookDTO book = new BookDTO();
        book.setAuthor("Raphael Montes");
        book.setLaunch_date(new Date());
        book.setPrice(95.00);
        book.setTitle("Suicida");

        return book;
    }

    public List<BookDTO> mockListDTO() {
        List<BookDTO> list = new ArrayList<>();
        BookDTO test = new BookDTO();

        for (int i = 0;i < 5; i++) {
            test.setAuthor("Pedro Lucas");
            test.setLaunch_date(new Date());
            test.setPrice(2.0 * (i+1));
            test.setTitle("Batista LTDA");
            list.add(test);
        }

        return list;
    }

    public List<Book> mockList() {
        List<Book> list = new ArrayList<>();
        Book book = new Book();

        for (int i = 0;i < 5; i++) {
            book.setId(1L);
            book.setAuthor("Maria Carmem");
            book.setLaunch_date(new Date());
            book.setPrice(3.0 * (i+1));
            book.setTitle("Carmem LTDA");
            list.add(book);
        }

        return list;
    }

}
