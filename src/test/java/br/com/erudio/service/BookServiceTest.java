package br.com.erudio.service;

import br.com.erudio.MockitoBook.MockBook;
import br.com.erudio.dto.BookCreateDTO;
import br.com.erudio.dto.BookDTO;
import br.com.erudio.mapper.custom.ObjectMapper;
import br.com.erudio.model.Book;
import br.com.erudio.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    private MockBook mock;

    @Mock
    private ObjectMapper map;

    @InjectMocks
    private BookService service;

    @Mock
    private BookRepository repository;

    @BeforeEach
    void setUp() {
        mock = new MockBook();
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void create() {
        BookCreateDTO bookCreate = mock.mockBookCreate(1L);
        Book book = mock.mockBook(1L);
        BookDTO dto = mock.mockBookDTO(1L);
        when(repository.save(any(Book.class))).thenReturn(book);
        when(map.parseObject(any(BookCreateDTO.class),eq(Book.class))).thenReturn(book);
        when(map.parseObject(any(Book.class),eq(BookDTO.class))).thenReturn(dto);

        BookDTO result = service.create(bookCreate);

        assertEquals("Raphael Montes", result.getAuthor());
        assertNotNull(result.getLaunch_date());
        assertEquals(95.00, result.getPrice());
    }

    @Test
    void findById() {
        Book book = mock.mockBook(1L);
        BookDTO bookDto = mock.mockBookDTO(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(book));
        when(map.parseObject(any(Book.class), eq(BookDTO.class))).thenReturn(bookDto);

        BookDTO result = service.findById(1L);

        assertEquals("Suicida", result.getTitle());
        assertEquals(95, result.getPrice());

    }

    @Test
    void findAll() {
        List<BookDTO> list = mock.mockListDTO();
        List<Book> list2 = mock.mockList();
        when(repository.findAll()).thenReturn(list2);
        when(map.parseList(anyList(),eq(BookDTO.class))).thenReturn(list);


        List<BookDTO> result = service.findAll();

        assertEquals("Pedro Lucas", result.get(0).getAuthor());
        assertEquals(10.0, result.get(4).getPrice());
    }

    @Test
    void delete() {
        Book book = mock.mockBook(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(book));

        service.delete(1L);

        verify(repository).delete(book);

    }

}