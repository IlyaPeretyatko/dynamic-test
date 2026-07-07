package ru.ilya.dynamic.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.ilya.dynamic.dto.ReadingResponse;
import ru.ilya.dynamic.mapper.ReadingMapper;
import ru.ilya.dynamic.repository.ReadingRepository;
import ru.ilya.dynamic.repository.BookRepository;
import ru.ilya.dynamic.repository.ClientRepository;
import ru.ilya.dynamic.model.Reading;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReadingService {
    private final ReadingRepository readingRepository;

    private final ClientRepository clientRepository;

    private final BookRepository bookRepository;

    private final ReadingMapper readingMapper;

    @Transactional(readOnly = true)
    public List<ReadingResponse> getAllReadings() {
        return readingRepository.findAll()
                .stream()
                .map(readingMapper::toReadingResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void create(Long clientId, Long bookId) {
        Reading reading = new Reading();
        reading.setClient(clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Client not found: " + clientId)));
        reading.setBook(bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + bookId)));
        readingRepository.save(reading);
    }
}
