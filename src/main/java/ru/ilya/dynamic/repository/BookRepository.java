package ru.ilya.dynamic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ilya.dynamic.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    boolean existsByIsbn(String isbn);

    boolean existsByIsbnAndIdNot(String isbn, Long id);
}
