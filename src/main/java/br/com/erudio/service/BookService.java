package br.com.erudio.service;

import br.com.erudio.controller.BookController;
import br.com.erudio.dto.BookCreateDTO;
import br.com.erudio.dto.BookDTO;
import br.com.erudio.mapper.custom.ObjectMapper;
import br.com.erudio.model.Book;
import br.com.erudio.repository.BookRepository;
import org.apache.coyote.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class BookService {

    private Logger logger = LoggerFactory.getLogger(BookService.class.getName());

    @Autowired
    private ObjectMapper map;

    @Autowired
    private BookRepository repository;

    public BookDTO create(BookCreateDTO book) {
        logger.warn("Creating Book");

        Book up = map.parseObject(book, Book.class);


        return map.parseObject(repository.save(up), BookDTO.class);
    }

    public BookDTO update(BookCreateDTO book) {
        logger.warn("Updating Book");

        Book db = repository.findById(book.getId()).orElse(null);

        db.setAuthor(book.getAuthor());
        db.setLaunch_date(book.getLaunch_date());
        db.setPrice(book.getPrice());
        db.setTitle(book.getTitle());

        return map.parseObject(repository.save(db), BookDTO.class);
    }

    public BookDTO findById(Long id) {

        logger.warn("Finding Book");

        Book book = repository.findById(id).orElse(null);

        BookDTO result = map.parseObject(book, BookDTO.class);

        Hateoas(result, book.getId());

        return result;
    }

    public List<BookDTO> findAll() {
        logger.warn("Finding All");

        List<Book> result = repository.findAll();

        List<BookDTO> hate = map.parseList(result, BookDTO.class);

        hate.forEach(ex -> Hateoas(ex, 1L));

        return hate;
    }

    public void delete(Long id) {
        logger.warn("Deleting Bok");

        Book delete = repository.findById(id).orElse(null);

        repository.delete(delete);
    }

    public void Hateoas(BookDTO book, Long id) {
        book.add(linkTo(methodOn(BookController.class).findById(id)).withSelfRel().withType("GET"));
        book.add(linkTo(methodOn(BookController.class).create(new BookCreateDTO())).withRel("create").withType("POST"));
        book.add(linkTo(methodOn(BookController.class).findAll()).withRel("findAll").withType("GET"));
        book.add(linkTo(methodOn(BookController.class).delete(id)).withRel("delete").withType("DELETE"));
    }

}
