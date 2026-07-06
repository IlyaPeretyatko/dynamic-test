package ru.ilya.dynamic.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.ilya.dynamic.dto.ReadingResponse;
import ru.ilya.dynamic.mapper.ReadingMapper;
import ru.ilya.dynamic.repository.ReadingRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReadingService {
    private final ReadingRepository readingRepository;

    private final ReadingMapper readingMapper;

    public List<ReadingResponse> getAllReadings() {
        return readingRepository.findAll()
                .stream()
                .map(readingMapper::toReadingResponse)
                .collect(Collectors.toList());
    }
}
