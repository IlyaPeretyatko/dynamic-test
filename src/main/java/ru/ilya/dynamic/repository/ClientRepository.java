package ru.ilya.dynamic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ilya.dynamic.model.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
