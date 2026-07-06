package ru.ilya.dynamic.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotNull;

@Getter
@Setter
public class ReadingForm {
    private Long clientId;

    private Long bookId;

}
