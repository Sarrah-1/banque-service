package com.example.banque_service.dto;

import com.example.banque_service.entities.TypeTransaction;
import lombok.*;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest {

    private Long compteId;
    private double montant;
    private Date date;
    private TypeTransaction type;
}