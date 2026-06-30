package com.ewallet.transaction_service.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@FeignClient(name="wallet-service")
public interface WalletClient {

    @PostMapping("/wallet/{userId}/debit")
    Object debit(@PathVariable Long userId, @RequestParam BigDecimal amount);

    @PostMapping("/wallet/{userId}/credit")
    Object credit(@PathVariable Long userId, @RequestParam BigDecimal amount);
}
