package com.example.bai5.aspect;

import com.example.bai5.exception.HighRiskException;
import com.example.bai5.exception.InvalidAddressException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
    @Before("execution(* com.example.bai5.service.TransactionService.*(..))")
    public void log(JoinPoint joinPoint) {
        Double money = (Double) joinPoint.getArgs()[0];
        Double balance = (Double) joinPoint.getArgs()[1];
        String address = (String) joinPoint.getArgs()[2];
        // Ghi log
        System.out.printf("Money: %f, Balance: %f, Address: %s", money, balance, address);
        // Kiểm tra
        if (money > 10000) throw new HighRiskException("Số tiền lớn hơn 10000");
        if (balance < money) throw new InvalidAddressException("Số dư không đủ");
        if (address == null || address.isBlank()) throw new InvalidAddressException("Địa chỉ không hợp lệ");
    }
}
