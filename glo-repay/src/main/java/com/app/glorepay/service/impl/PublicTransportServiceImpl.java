package com.app.glorepay.service.impl;

import com.app.glorepay.entity.Employee;
import com.app.glorepay.entity.PublicTransport;
import com.app.glorepay.exception.ResourceNotFoundException;
import com.app.glorepay.payload.PublicTransportDto;
import com.app.glorepay.repository.EmployeeRepository;
import com.app.glorepay.repository.PublicTransportRepository;
import com.app.glorepay.service.PublicTransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class PublicTransportServiceImpl implements PublicTransportService {

    @Autowired
    private PublicTransportRepository publicTransportRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    public PublicTransportDto createPublicTransport(Long empId, PublicTransportDto dto) {
        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", empId));

        PublicTransport pt = new PublicTransport();
        pt.setType(dto.getType());
        pt.setAmount(dto.getAmount());
        pt.setEmployee(employee);

        try {
            Date parsedDate = dateFormat.parse(dto.getDate());
            pt.setDate(parsedDate);
        } catch (Exception e) {
            throw new RuntimeException("Invalid date format. Expected yyyy-MM-dd");
        }

        PublicTransport saved = publicTransportRepository.save(pt);
        return mapToDto(saved);
    }

    @Override
    public PublicTransportDto getPublicTransportById(Long empId, Long publicTransportId) {
        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", empId));

        PublicTransport pt = publicTransportRepository.findById(publicTransportId)
                .orElseThrow(() -> new ResourceNotFoundException("PublicTransport", "id", publicTransportId));

        if (!pt.getEmployee().getId().equals(employee.getId())) {
            throw new RuntimeException("This transport record doesn't belong to the given employee.");
        }

        return mapToDto(pt);
    }

    private PublicTransportDto mapToDto(PublicTransport pt) {
        PublicTransportDto dto = new PublicTransportDto();
        dto.setId(pt.getId());
        dto.setType(pt.getType());
        dto.setAmount(pt.getAmount());
        dto.setDate(dateFormat.format(pt.getDate()));
        return dto;
    }
}
