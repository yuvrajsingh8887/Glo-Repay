package com.app.glorepay.controller;

import com.app.glorepay.payload.FoodDto;
import com.app.glorepay.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@Validated
@RestController
@RequestMapping("/api/employees/{empId}/food")
public class FoodController {

    @Autowired
    private FoodService foodService;

    // Create food for an employee
    @PostMapping
    public ResponseEntity<FoodDto> createFood(@PathVariable("empId") Long empId,
                                              @Valid @RequestBody FoodDto foodDto) {
        FoodDto createdFood = foodService.createFood(empId, foodDto);
        return ResponseEntity.ok(createdFood);
    }

    // Get food by employee ID and food ID
    @GetMapping("/{foodId}")
    public ResponseEntity<FoodDto> getFoodById(@PathVariable("empId") Long empId,
                                               @PathVariable("foodId") Long foodId) {
        FoodDto foodDto = foodService.getFoodById(empId, foodId);
        return ResponseEntity.ok(foodDto);
    }
}
