package ru.ilya.dynamic.mapper;

import org.springframework.stereotype.Component;
import ru.ilya.dynamic.dto.ReadingResponse;
import ru.ilya.dynamic.model.Book;
import ru.ilya.dynamic.model.Client;
import ru.ilya.dynamic.model.Reading;

@Component
public class ReadingMapper {

    public ReadingResponse toReadingResponse(Reading reading) {
        ReadingResponse readingResponse = new ReadingResponse();
        Client client = reading.getClient();
        Book book = reading.getBook();
        readingResponse.setName(client.getName());
        readingResponse.setBirthDate(client.getBirthDate());
        readingResponse.setAuthor(book.getAuthor());
        readingResponse.setTitle(book.getTitle());
        readingResponse.setIsbn(book.getIsbn());
        readingResponse.setTakenAt(reading.getTakenAt());
        return readingResponse;
    }
}
