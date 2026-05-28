package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.exception.BookNotFoundException;
import com.example.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        return books;
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> {
                    return new BookNotFoundException("Book not found with id: " + id);
                });
    }

    public Book createBook(Book book) {
        Book savedBook = bookRepository.save(book);
        return savedBook;
    }

    public Book updateBook(Long id, Book updatedBook) {
        Book existingBook = getBookById(id);
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setCategory(updatedBook.getCategory());
        existingBook.setQuantity(updatedBook.getQuantity());

        Book savedBook = bookRepository.save(existingBook);

        return savedBook;
    }

    public Book patchBook(Long id, Map<String, Object> updates) {
        Book existingBook = getBookById(id);
        if (updates.containsKey("title")) {
            existingBook.setTitle((String) updates.get("title"));
        }

        if (updates.containsKey("author")) {
            existingBook.setAuthor((String) updates.get("author"));
        }

        if (updates.containsKey("category")) {
            existingBook.setCategory((String) updates.get("category"));
        }

        if (updates.containsKey("quantity")) {
            existingBook.setQuantity((Integer) updates.get("quantity"));
        }

        Book savedBook = bookRepository.save(existingBook);
        return savedBook;
    }

    public void deleteBook(Long id) {
        Book existingBook = getBookById(id);
        bookRepository.delete(existingBook);
    }
}
