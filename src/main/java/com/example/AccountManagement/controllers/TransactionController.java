package com.example.AccountManagement.controllers;

import com.example.AccountManagement.common.ReceiptGenerator;
import com.example.AccountManagement.dtos.BalanceResponse;
import com.example.AccountManagement.dtos.TransactionReceiptDTO;
import com.example.AccountManagement.dtos.TransactionRequest;
import com.example.AccountManagement.dtos.TransactionResponse;
import com.example.AccountManagement.models.Transaction;
import com.example.AccountManagement.services.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;
    private final ReceiptGenerator receiptGenerator;

    @PostMapping
    public ResponseEntity<TransactionReceiptDTO> save(@Valid @RequestBody TransactionRequest transactionRequest){
        TransactionResponse details = transactionService.processTransaction(transactionRequest);
        String stringBuilder = receiptGenerator.generateReceipt(details);

        TransactionReceiptDTO finalResponse = new TransactionReceiptDTO(stringBuilder,details);
        return new ResponseEntity<>(finalResponse,HttpStatus.CREATED);
    }

    @PatchMapping("/{transactionId}")
    public ResponseEntity<Transaction> update(@RequestBody Transaction transaction,@PathVariable Long transactionId){
        return ResponseEntity.ok(this.transactionService.updateTransaction(transaction, transactionId));
    }

    @GetMapping("/history/{accountId}")
    public ResponseEntity<List<TransactionResponse>> getAccountHistory(@PathVariable Long accountId){
        List<TransactionResponse> history = transactionService.getAccountHistory(accountId);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponse> getTransactionById(@PathVariable Long transactionId){
        return ResponseEntity.ok(this.transactionService.getTransactionById(transactionId));
    }

    @GetMapping("/{accountId}/balance")
    public ResponseEntity<BalanceResponse> getAccountBalance(@PathVariable Long accountId){
        BalanceResponse balance = transactionService.getAccountBalance(accountId);
        return ResponseEntity.ok(balance);
    }

    @PutMapping("{transactionId}/reactivate")
    public ResponseEntity<Void> reactivate(@PathVariable Long transactionId){
        try {
            transactionService.reactivate(transactionId);
            return ResponseEntity.ok().build();
        }
        catch (NoSuchElementException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch (IllegalStateException e){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{transactionId}")
    public ResponseEntity<Void> softDelete(@PathVariable Long transactionId){
        try {
            transactionService.softDelete(transactionId);
            return ResponseEntity.noContent().build();
        }
        catch (NoSuchElementException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch (IllegalStateException e){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAllTransactions(){
        List<TransactionResponse> transactionResponseList = transactionService.getAllTransactions();
        return new ResponseEntity<>(transactionResponseList,HttpStatus.OK);
    }
}
