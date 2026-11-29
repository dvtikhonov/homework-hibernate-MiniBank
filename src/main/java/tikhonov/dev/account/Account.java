package tikhonov.dev.account;

import tikhonov.dev.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Банковский счет. Таблица {@code accounts}, владелец хранится в {@code user_id}.
 */
@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "money_amount", nullable = false)
    private int moneyAmount;

    /**
     * Конструктор для Hibernate.
     */
    public Account() {
    }

    /**
     * @return идентификатор счета или {@code null}, пока счет не сохранен
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id идентификатор счета
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return владелец счета
     */
    public User getUser() {
        return user;
    }

    /**
     * @param user владелец счета
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * @return текущий баланс
     */
    public int getMoneyAmount() {
        return moneyAmount;
    }

    /**
     * @param moneyAmount новый баланс
     */
    public void setMoneyAmount(int moneyAmount) {
        this.moneyAmount = moneyAmount;
    }

    /**
     * @return краткое описание счета: id, владелец и баланс
     */
    @Override
    public String toString() {
        Long userId = user == null ? null : user.getId();
        return "Account{id=" + id + ", userId=" + userId + ", moneyAmount=" + moneyAmount + "}";
    }
}