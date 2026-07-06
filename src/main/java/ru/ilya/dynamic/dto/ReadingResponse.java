package ru.ilya.dynamic.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@Schema(description = "Information about the client and the borrowed book")
public class ReadingResponse {
    @Schema(description = "Client full name")
    private String name;

    @Schema(description = "Client birth date")
    private LocalDate birthDate;

    @Schema(description = "Book title")
    private String title;

    @Schema(description = "Book author")
    private String author;

    @Schema(description = "Book ISBN")
    private String isbn;

    @Schema(description = "Book taken date and time")
    private LocalDateTime takenAt;
}
