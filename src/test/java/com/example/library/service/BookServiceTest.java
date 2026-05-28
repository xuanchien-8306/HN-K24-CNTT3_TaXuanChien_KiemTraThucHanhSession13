package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.exception.BookNotFoundException;
import com.example.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book book;

    @BeforeEach
    void setUp() {
        book = new Book(
                1L,
                "Clean Code",
                "Robert Martin",
                "Programming",
                10
        );
    }

    @Test
    void getAllBooks_returnList() {
        when(bookRepository.findAll()).thenReturn(List.of(book, book));
        List<Book> result = bookService.getAllBooks();
        assertEquals(2, result.size());
    }

    @Test
    void getBookById_found() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        Book result = bookService.getBookById(1L);
        assertEquals("Clean Code", result.getTitle());
    }

    @Test
    void getBookById_notFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(
                BookNotFoundException.class,
                () -> bookService.getBookById(1L)
        );
    }

    @Test
    void createBook_success() {
        when(bookRepository.save(book)).thenReturn(book);
        Book result = bookService.createBook(book);
        assertEquals(book, result);
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    void deleteBook_notFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(
                BookNotFoundException.class,
                () -> bookService.deleteBook(1L)
        );

        verify(bookRepository, never()).delete(any());
    }
}