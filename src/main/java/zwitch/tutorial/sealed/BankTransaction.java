package zwitch.tutorial.sealed;

import java.math.BigDecimal;

public sealed interface BankTransaction permits BankTransaction.Deposit, BankTransaction.Withdrawal, BankTransaction.Fee {

    BigDecimal amount();

    record Deposit(BigDecimal amount) implements BankTransaction {
    }

    record Withdrawal(BigDecimal amount) implements BankTransaction {
    }

    record Fee(String reason, BigDecimal amount) implements BankTransaction {
    }
}
