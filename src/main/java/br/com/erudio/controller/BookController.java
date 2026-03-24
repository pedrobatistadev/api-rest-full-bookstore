package br.com.erudio.controller;

import br.com.erudio.dto.BookCreateDTO;
import br.com.erudio.dto.BookDTO;
import br.com.erudio.model.Book;
import br.com.erudio.service.BookService;
import com.zaxxer.hikari.metrics.IMetricsTracker;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.flywaydb.core.experimental.MetaData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.print.attribute.standard.Media;
import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookController implements BookControllerDoc {

    @Autowired
    private BookService service;

    @Override
    public BookDTO create(@RequestBody BookCreateDTO book) {
        return service.create(book);
    }

    @Override
    public BookDTO update(@RequestBody BookCreateDTO book) {
        return service.update(book);
    }

    @Override
    public BookDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @Override
    public List<BookDTO> findAll() {
        return service.findAll();
    }

    @Override
    public ResponseEntity<Object> delete(@PathVariable Long id) {
        service.delete(id);

        return ResponseEntity.noContent().build();
    }

}
