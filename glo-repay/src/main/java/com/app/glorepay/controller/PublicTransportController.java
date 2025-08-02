package com.app.glorepay.controller;

import com.app.glorepay.payload.PublicTransportDto;
import com.app.glorepay.service.PublicTransportService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.constraints.NotNull;

@Validated
@RestController
@RequestMapping("/api/employees/{empId}/public_transports")
public class PublicTransportController {

    @Autowired
    private PublicTransportService publicTransportService;

    @PostMapping
    public ResponseEntity<PublicTransportDto> createPublicTransport(
            @PathVariable Long empId,
            @Valid @RequestBody PublicTransportDto publicTransportDto) {

        PublicTransportDto created = publicTransportService.createPublicTransport(empId, publicTransportDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{ptId}")
    public ResponseEntity<PublicTransportDto> getPublicTransportById(
            @PathVariable Long empId,
            @PathVariable Long ptId) {

        PublicTransportDto dto = publicTransportService.getPublicTransportById(empId, ptId);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }
}
