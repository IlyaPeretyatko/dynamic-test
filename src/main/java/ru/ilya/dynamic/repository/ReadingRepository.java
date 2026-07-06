package ru.ilya.dynamic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ilya.dynamic.model.Reading;

public interface ReadingRepository extends JpaRepository<Reading, Long> {
}
