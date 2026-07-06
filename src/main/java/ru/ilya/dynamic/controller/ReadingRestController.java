package ru.ilya.dynamic.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.ilya.dynamic.dto.ReadingResponse;
import ru.ilya.dynamic.service.ReadingService;

import java.util.List;

@Tag(name = "Readings", description = "REST API")
@RestController
@RequestMapping("/api/readings")
@RequiredArgsConstructor
public class ReadingRestController {
    private final ReadingService readingService;

    @Operation(summary = "Get all clients with the borrowed books")
    @GetMapping
    public ResponseEntity<List<ReadingResponse>> getAllReadings() {
        return ResponseEntity.ok(readingService.getAllReadings());
    }
}
