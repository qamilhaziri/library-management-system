package com.library.libraryapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookDTO {

    private Long Id;

    @NotBlank(message = "Fill title with Data !")
    private String title;

    @NotBlank(message = "Fill author with Data !")
    private String author;

    @NotBlank(message = "Fill isbn with Data !")
    private String isbn;

    @NotBlank(message = "Fill publisher with Data !")
    private String publisher;

    @NotNull(message = "Fill yearOfPublication with Data !")
    private Integer yearOfPublication;

    @NotBlank(message = "Fill placeOfPublication with Data !")
    private String placeOfPublication;

    @NotNull(message = "Fill noOfAvailableCopies with Data !")
    private Integer noOfAvailableCopies;

    @NotNull(message = "Fill barcodeNumber with Data !")
    private String barcodeNumber;


}
