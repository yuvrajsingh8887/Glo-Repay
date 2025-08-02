package com.app.glorepay.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/*
    * Add the appropriate annotation for the fields to handle the validation
      using hibernate validator. Requirements are:
      * type should not be null or blank
      * date should not be null
      * amount should not be null and should be a positive number
 */

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PublicTransportDto {
    private Long id;

    @NotBlank(message = "Type must not be blank")
    @NotNull(message = "Type must not be null")
    private String type;

    @NotBlank(message = "Date must not be blank")
    @NotNull(message = "Date must not be null")
    private String date;

    @NotNull(message = "Amount must not be null")
    @Positive(message = "Amount must be a positive number")
    private Integer amount;
}
