package com.example.AccountManagement.common;

import com.example.AccountManagement.dtos.TransactionResponse;
import org.apache.kafka.common.utils.Java;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Component
public class ReceiptGenerator {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd MMMM yyyy 'a' HH:mm:ss", Locale.FRENCH);


    public String generateReceipt(TransactionResponse transactionResponse){
        String formattedDate = transactionResponse.getDateTransaction()
                .atZone(java.time.ZoneId.systemDefault())
                .format(FORMATTER);

        StringBuilder stringBuilder =new StringBuilder();
        stringBuilder.append("=========================================\n");
        stringBuilder.append("RECEPTION DE TRANSACTION ");
        stringBuilder.append("=========================================\n");
        stringBuilder.append(String.format("Date et heure : %s\n", formattedDate));
        stringBuilder.append(String.format("Type de transaction : %s\n", mapTypeToFrench(transactionResponse.getTransactionType().name())));
        stringBuilder.append(String.format("Montant : %.2f €\n", transactionResponse.getAmount()));
        stringBuilder.append("-----------------------------------------\n");
        stringBuilder.append(String.format("Compte Source ID : %d\n", transactionResponse.getAccountId()));

        if (transactionResponse.getTargetAccountId()!=null){
            stringBuilder.append(String.format("Compte Destinataire ID : %d\n", transactionResponse.getTargetAccountId()));
        }

        stringBuilder.append(String.format("Référence unique : %s\n", transactionResponse.getReference()));
        stringBuilder.append(String.format("Statut : %s\n", transactionResponse.getStatusTransactions().name()));
        stringBuilder.append("=========================================\n");

        return stringBuilder.toString();
    }

    private String mapTypeToFrench(String type){
        return switch (type) {
            case "DEPOSIT" -> "Dépôt (Crédit)";
            case "WITHDRAWAL" -> "Retrait (Débit)";
            case "PAYMENT" -> "Paiement (Débit)";
            case "TRANSFER" -> "Virement";
            default -> type;
        };
    }
}
