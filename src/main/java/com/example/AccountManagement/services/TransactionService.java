package com.example.AccountManagement.services;

import com.example.AccountManagement.dtos.SimpleTransactionRequest;
import com.example.AccountManagement.dtos.TransactionResponse;
import com.example.AccountManagement.dtos.TransferRequest;
import com.example.AccountManagement.exception.AccountNotFoundException;
import com.example.AccountManagement.exception.InsufficientBalanceException;
import com.example.AccountManagement.exception.UnauthorizedTransferException;
import com.example.AccountManagement.mappers.TransactionMapper;
import com.example.AccountManagement.models.Account;
import com.example.AccountManagement.models.Transaction;
import com.example.AccountManagement.models.TransactionStatus;
import com.example.AccountManagement.models.TransactionType;
import com.example.AccountManagement.repositories.AccountRepo;
import com.example.AccountManagement.repositories.TransactionRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.task.TaskExecutionProperties;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepo transactionRepo;
    private final AccountRepo accountRepo;
    private final TransactionMapper transactionMapper;


    @Transactional
    public void transfer(TransferRequest request, Long currentUserId) throws UnauthorizedTransferException {

        Account sourceAccount = accountRepo.findByAccountNumber(request.getSourceAccountNumber())
                .orElseThrow(()-> new AccountNotFoundException("account issuer not found!!"));

        Account destinationAccount = accountRepo.findByAccountNumber(request.getDestinationAccountNumber())
                .orElseThrow(()-> new AccountNotFoundException("account recipient not found!!"));

        //controle de securite et solde
        if (!sourceAccount.getClient().getUserId().equals(currentUserId)){
            throw new UnauthorizedTransferException("acces non autorise au compte emetteur");
        }

        if (sourceAccount.getBalance().compareTo(request.getAmount())<0){
            throw new InsufficientBalanceException("solde insuffisant");
        }

        //operation financiere

        //debit(source)
        sourceAccount.setBalance(sourceAccount.getBalance().subtract(request.getAmount()));
        accountRepo.save(sourceAccount);

        //credit(destinataire)
        destinationAccount.setBalance(destinationAccount.getBalance().add(request.getAmount()));
        accountRepo.save(destinationAccount);

        // --- 4. ENREGISTREMENT DE L'HISTORIQUE (TRANSACTION) ---

        // 4.1. Transaction de DÉBIT (pour l'historique du compte source)
        Transaction debitTransaction = createTransactionRecord(
                sourceAccount,
                destinationAccount,
                request.getAmount().negate(), // Montant négatif pour le débit
                request.getDescription(),
                TransactionType.INTERNAL_TRANSFER // Assurez-vous de gérer les transferts externes si nécessaire
        );
        transactionRepo.save(debitTransaction);

        // 4.2. Transaction de CRÉDIT (pour l'historique du compte destinataire)
        Transaction creditTransaction = createTransactionRecord(
                destinationAccount,
                sourceAccount,
                request.getAmount(), // Montant positif pour le crédit
                request.getDescription(),
                TransactionType.INTERNAL_TRANSFER
        );
        transactionRepo.save(creditTransaction);

        // Si la base de données échoue à l'une des étapes 3 ou 4, @Transactional annule tout.
    }

    // Méthode utilitaire pour créer l'enregistrement de transaction (réduction de la redondance)
    private Transaction createTransactionRecord(Account account, Account targetAccount, BigDecimal amount, String description, TransactionType type) {
        Transaction tx = new Transaction();
        tx.setType(type);
        tx.setAmount(amount);
        tx.setAccount(account);
        tx.setTargetAccount(targetAccount);
        tx.setTransactionDate(Instant.now());
        tx.setDescription(description);
        tx.setActive(true);
        tx.setStatus(TransactionStatus.COMPLETED); // Statut réussi
        return tx;
    }

    @Transactional
    public void deposit(SimpleTransactionRequest request, Long currentUserId) throws UnauthorizedTransferException {

        Account account = accountRepo.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(()-> new AccountNotFoundException("account recipient not found!!"));

        if (!account.getClient().getUserId().equals(currentUserId)){
            throw new UnauthorizedTransferException("L'utilisateur n'est pas autorisé à déposer de l'argent sur ce compte.");
        }

        BigDecimal amount = request.getAmount();
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Le montant du dépôt doit être positif.");
        }

        //operation financiere (credit)
        account.setBalance(account.getBalance().add(amount));
        accountRepo.save(account);

        //enregistrement de l'historique
        Transaction depositTransaction = createTransactionRecord(
                account,
                null,
                amount,
                request.getDescription()!=null ? request.getDescription() : "Depot de fonds!!",
                TransactionType.DEPOSIT
        );
        transactionRepo.save(depositTransaction);

    }

    @Transactional
    public void withdraw(SimpleTransactionRequest request,Long currentUserId) throws UnauthorizedTransferException {

        Account account = accountRepo.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(()-> new AccountNotFoundException("account recipient not found!!"));

        if (!account.getClient().getUserId().equals(currentUserId)){
            throw new UnauthorizedTransferException("L'utilisateur n'est pas autorisé à effectuer un retrait sur ce compte.");
        }

        BigDecimal amount = request.getAmount();

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Le montant du retrait doit être positif.");
        }

        if (account.getBalance().compareTo(amount) < 0){
            throw new InsufficientBalanceException("Solde insuffisant pour effectuer le retrait.");
        }

        account.setBalance(account.getBalance().subtract(amount));
        accountRepo.save(account);


        // 5. ENREGISTREMENT DE L'HISTORIQUE
        Transaction withdrawalTransaction = createTransactionRecord(
                account,
                null, // Pas de compte cible pour un retrait
                amount.negate(), // Montant négatif pour le débit
                request.getDescription() != null ? request.getDescription() : "Retrait de fonds",
                TransactionType.WITHDRAWAL
        );
        transactionRepo.save(withdrawalTransaction);
    }

    @Transactional
    public List<TransactionResponse> getTransactionHistory(Long userId){

        List<Transaction> transactions = transactionRepo.findByAccountClientUserId(userId);

        if (transactions.isEmpty()){
            return List.of();
        }

        return transactions.stream()
                .map(transactionMapper::toDto)
                .collect(Collectors.toList());
    }

}
