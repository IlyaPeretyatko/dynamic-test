package ru.ilya.dynamic.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.ilya.dynamic.model.Book;
import ru.ilya.dynamic.repository.BookRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository repository;

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Книга не найдена: " + id));
    }

    @Transactional
    public Book save(Book book) {
        book.setTitle(book.getTitle().trim());
        book.setAuthor(book.getAuthor().trim());
        book.setIsbn(book.getIsbn().trim());
        return repository.save(book);
    }

    @Transactional(readOnly = true)
    public boolean isbnExists(Book book) {
        return book.getId() == null
                ? repository.existsByIsbn(book.getIsbn().trim())
                : repository.existsByIsbnAndIdNot(book.getIsbn().trim(), book.getId());
    }
}
