package com.example.bai5.controller;

import com.example.bai5.service.TransactionService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class TransactionController {
    private TransactionService transactionService;

    @GetMapping
    public String transfer() {
        transactionService.transfer(100000.0, 2000.0, "123");
        return "tranfer";
    }
}
