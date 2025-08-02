package com.app.glorepay.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

/*
    * Add the appropriate annotation for the fields to handle the validation
      using hibernate validator. Requirements are:
      * type should not be null or blank
      * date should not be null
      * miles should not be null and should be a positive number
      * amount should not be null and should be a positive number
 */

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PrivateTransportDto {

    private Long id;

    @NotNull(message = "Type cannot be null")
    @NotBlank(message = "Type cannot be blank")
    private String type;

    @NotNull(message = "Date cannot be null")
    private Date date;

    @NotNull(message = "Miles cannot be null")
    @Positive(message = "Miles must be a positive number")
    private Integer miles;

    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be a positive number")
    private Integer amount;
}
