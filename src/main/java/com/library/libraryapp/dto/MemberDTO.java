package com.library.libraryapp.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class MemberDTO {

    private Long id;

    @NotBlank(message = "Fill firstName with Data !")
    private String firstName;

    @NotBlank(message = "Fill lastName with Data !")
    private String lastName;

    @NotBlank(message = "Fill publisher with Data !")
    private String dateOfBirth;

    @Valid
    @NotNull(message = "Fill address with Data !")
    private AddressDTO address;

    @Email(message = "Incorrect email !")
    private String email;

    private String phone;

    @NotBlank(message = "Fill barcodeNuber with Data !")
    @Positive(message = "BarcodeNumber must be positive Number !")
    private String barcodeNumber;

    @NotBlank(message = "Fill membershipStarted with Data !")
    private String membershipStarted;

    private String membershipEnded;

    @NotNull(message = "Fill isActive with Data !")
    private Boolean isActive;

}
