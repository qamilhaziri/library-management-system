package com.library.libraryapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NonNull;

@Data
public class AddressDTO {

    private Long id;

    @NotBlank(message = "Fill streetName with Data !")
    private String streetName;

    @NotBlank(message = "Fill streetNumber with Data !")
    private String streetNumber;

    @Positive(message = "ZipCode must be positive Number !")
    private String zipCode;

    @NotBlank(message = "Fill placeName with Data !")
    private String placeName;

    @NotBlank(message = "Fill country with Data !")
    private String country;

    private String additionalInfo;
}
