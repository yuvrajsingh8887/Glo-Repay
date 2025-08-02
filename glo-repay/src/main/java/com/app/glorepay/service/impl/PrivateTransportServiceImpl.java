package com.app.glorepay.service.impl;

import com.app.glorepay.entity.Employee;
import com.app.glorepay.entity.PrivateTransport;
import com.app.glorepay.exception.ResourceNotFoundException;
import com.app.glorepay.payload.PrivateTransportDto;
import com.app.glorepay.repository.EmployeeRepository;
import com.app.glorepay.repository.PrivateTransportRepository;
import com.app.glorepay.service.PrivateTransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PrivateTransportServiceImpl implements PrivateTransportService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PrivateTransportRepository privateTransportRepository;

    @Override
    public PrivateTransportDto createPrivateTransport(Long id, PrivateTransportDto dto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", id));

        PrivateTransport transport = new PrivateTransport();
        transport.setType(dto.getType());
        transport.setDate(dto.getDate());
        transport.setMiles(dto.getMiles());
        transport.setAmount(dto.getAmount());
        transport.setEmployee(employee);

        PrivateTransport saved = privateTransportRepository.save(transport);
        return mapToDto(saved);
    }

    @Override
    public PrivateTransportDto getPrivateTransportById(Long id, Long privateTransportId) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", id));

        PrivateTransport transport = privateTransportRepository.findById(privateTransportId)
                .orElseThrow(() -> new ResourceNotFoundException("PrivateTransport", "id", privateTransportId));

        if (!transport.getEmployee().getId().equals(employee.getId())) {
            throw new RuntimeException("Private transport record does not belong to the given employee.");
        }

        return mapToDto(transport);
    }

    private PrivateTransportDto mapToDto(PrivateTransport transport) {
        PrivateTransportDto dto = new PrivateTransportDto();
        dto.setId(transport.getId());
        dto.setType(transport.getType());
        dto.setDate(transport.getDate());
        dto.setMiles(transport.getMiles());
        dto.setAmount(transport.getAmount());
        return dto;
    }
}
