package com.app.glorepay.controller;

import com.app.glorepay.payload.PrivateTransportDto;
import com.app.glorepay.service.PrivateTransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
@Validated
@RestController
@RequestMapping("/api/employees/{empId}/private-transport")
public class PrivateTransportController {

    @Autowired
    private PrivateTransportService privateTransportService;

    @PostMapping
    public ResponseEntity<PrivateTransportDto> createPrivateTransport(
            @PathVariable("empId") Long empId,
            @Valid @RequestBody PrivateTransportDto transportDto) {

        PrivateTransportDto created = privateTransportService.createPrivateTransport(empId, transportDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{transportId}")
    public ResponseEntity<PrivateTransportDto> getPrivateTransportById(
            @PathVariable("empId") Long empId,
            @PathVariable("transportId") Long transportId) {

        PrivateTransportDto dto = privateTransportService.getPrivateTransportById(empId, transportId);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }
}
