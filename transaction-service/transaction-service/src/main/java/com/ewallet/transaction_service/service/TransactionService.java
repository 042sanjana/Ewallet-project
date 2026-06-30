package com.ewallet.transaction_service.service;

import com.ewallet.transaction_service.client.WalletClient;
import com.ewallet.transaction_service.entity.Transaction;
import com.ewallet.transaction_service.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final WalletClient walletClient;

    @Transactional
    public Transaction transfer(Long senderUserId, Long receiverUserId, BigDecimal amount,String description) {

        Transaction tx = Transaction.builder()
                .senderUserId(senderUserId)
                .receiverUserId(receiverUserId)
                .description(description)
                .amount(amount)
                .status(Transaction.Status.PENDING)
                .build();
        tx = transactionRepository.save(tx);

        try {
            walletClient.debit(senderUserId, amount);
            log.info("Debited sender userId={} for amount={}", senderUserId, amount);


            walletClient.credit(receiverUserId, amount);
            log.info("Credited receiver userId={} for amount={}", receiverUserId, amount);


            tx.setStatus(Transaction.Status.SUCCESS);
            return transactionRepository.save(tx);

        } catch (Exception e) {
            tx.setStatus(Transaction.Status.FAILED);
            transactionRepository.save(tx);
            log.error("Transaction failed: {}", e.getMessage());
            throw new RuntimeException("Transaction failed: " + e.getMessage());
        }
        }

    public List<Transaction> getTransactions(Long userId) {
        return transactionRepository.findUserTransactions(userId);
    }
}
