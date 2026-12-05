package tikhonov.dev.account;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Настройки счетов из {@code application.properties}.
 */
@Component
public class AccountProperties {

    private final int defaultAmount;
    private final double transferCommission;

    /**
     * @param defaultAmount      начальный баланс нового счета, неотрицательный
     * @param transferCommission доля комиссии за перевод между разными пользователями, от 0 до 1
     */
    public AccountProperties(
            @Value("${account.default-amount}") int defaultAmount,
            @Value("${account.transfer-commission}") double transferCommission
    ) {
        if (defaultAmount < 0) {
            throw new IllegalArgumentException("account.default-amount must be >= 0");
        }
        if (!Double.isFinite(transferCommission) || transferCommission < 0 || transferCommission > 1) {
            throw new IllegalArgumentException(
                    "account.transfer-commission must be a finite value in [0, 1]");
        }
        this.defaultAmount = defaultAmount;
        this.transferCommission = transferCommission;
    }

    /**
     * @return начальный баланс нового счета
     */
    public int getDefaultAmount() {
        return defaultAmount;
    }

    /**
     * @return доля комиссии за перевод между разными пользователями, от 0 до 1
     */
    public double getTransferCommission() {
        return transferCommission;
    }
}