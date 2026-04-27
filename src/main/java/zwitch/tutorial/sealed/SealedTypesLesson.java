package zwitch.tutorial.sealed;

import java.math.BigDecimal;

public final class SealedTypesLesson {

    public BigDecimal apply(BigDecimal initialBalance, BankTransaction transaction) {
        return switch (transaction) {
            case BankTransaction.Deposit(var amount) -> initialBalance.add(amount);
            case BankTransaction.Withdrawal(var amount) -> initialBalance.subtract(amount);
            case BankTransaction.Fee(String reason, var amount) -> applyFee(initialBalance, reason, amount);
        };
    }

    private BigDecimal applyFee(BigDecimal balance, String reason, BigDecimal amount) {
        if (reason.isBlank()) {
            throw new IllegalArgumentException("Fee reason cannot be blank");
        }
        return balance.subtract(amount);
    }
}
