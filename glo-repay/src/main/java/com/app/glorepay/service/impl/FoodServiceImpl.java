package com.app.glorepay.service.impl;

import com.app.glorepay.entity.Employee;
import com.app.glorepay.entity.Food;
import com.app.glorepay.payload.FoodDto;
import com.app.glorepay.repository.EmployeeRepository;
import com.app.glorepay.repository.FoodRepository;
import com.app.glorepay.service.FoodService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public FoodDto createFood(Long employeeId, FoodDto foodDto) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + employeeId));

        Food food = mapToEntity(foodDto);
        food.setEmployee(employee);

        Food savedFood = foodRepository.save(food);

        return mapToDto(savedFood);
    }

    @Override
    public FoodDto getFoodById(Long employeeId, Long foodId) {
        Food food = foodRepository.findById(foodId)
                .orElseThrow(() -> new EntityNotFoundException("Food not found with id: " + foodId));

        if (!food.getEmployee().getId().equals(employeeId)) {
            throw new IllegalArgumentException("Food does not belong to the given employee."+ foodId);
        }

        return mapToDto(food);
    }

    private FoodDto mapToDto(Food food) {
        FoodDto dto = new FoodDto();
        dto.setId(food.getId());
        dto.setType(food.getType());
        dto.setDate(food.getDate());
        dto.setAmount(food.getAmount());
        return dto;
    }

    private Food mapToEntity(FoodDto dto) {
        Food food = new Food();
        food.setType(dto.getType());
        food.setDate(dto.getDate());
        food.setAmount(dto.getAmount());
        return food;
    }
}
