package com.example.minibankAPI.service;

import java.math.BigDecimal;

public class TransactionServiceTest {
    @ExtendWith(MockitoExtension.class)
    class TransactionServiceTest {

        @InjectMocks
        private TransactionService transactionService; // Ainda nem existe!

        @Test
        void shouldThrowExceptionWhenDepositAmountIsNegative() {
            // Cenario
            BigDecimal amount = new BigDecimal("-100.00");
            Long accountId = 1L;

            // Execução & Verificação
            Assertions.assertThrows(IllegalArgumentException.class, () -> {
                transactionService.deposit(accountId, amount);
            });
        }
    }
}
