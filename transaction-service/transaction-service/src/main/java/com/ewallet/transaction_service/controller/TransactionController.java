package com.ewallet.transaction_service.controller;
import com.ewallet.transaction_service.entity.Transaction;
import com.ewallet.transaction_service.service.TransactionService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequiredArgsConstructor
 public class TransactionController {
    private final TransactionService transactionService;

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@RequestBody TransferRequest request) {

        return ResponseEntity.ok(
                transactionService.transfer(
                        request.getSenderUserId(),
                        request.getReceiverUserId(),
                        request.getAmount(),
                        request.getDescription()
                )

        );

    }


    @GetMapping("/history/{userId}")
    public ResponseEntity<List<Transaction>> history(@PathVariable Long userId) {
       ;

        return ResponseEntity.ok(transactionService.getTransactions(userId));


    }
    @Data
    static class TransferRequest{
        private Long senderUserId;
        private Long receiverUserId;
        private BigDecimal amount;
        private String description;
    }
}

