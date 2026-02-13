package com.library.libraryapp.dto;

import com.library.libraryapp.entity.CheckoutRegister;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.springframework.validation.annotation.Validated;

@Data
public class RegisterDTO {

    private Long id;

    @NotNull(message = "Fill memberId with Data !")
    @Positive(message = "MemberId must be positive integer !")
    private Long memberId;

    @NotNull(message = "Fill bookId with Data !")
    @Positive(message = "BookId must be positive integer !")
    private Long bookId;

    @NotNull(message = "Fill checkoutDate with Data !")
    private String checkoutDate;

    private String dueDate;

    private String returnDate;

    private Double overdueFine;
}
