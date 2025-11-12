package com.example.AccountManagement.dtos;

import com.example.AccountManagement.models.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.NotBlank;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransferRequest {


    private String sourceAccountNumber;
    private String destinationAccountNumber;

    @NotNull @DecimalMin(value = "0.01")
    private BigDecimal amount;

    private String description;

}
