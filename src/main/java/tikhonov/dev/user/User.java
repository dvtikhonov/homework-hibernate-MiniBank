package tikhonov.dev.user;

import tikhonov.dev.account.Account;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Пользователь банка. Таблица {@code users}.
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "login", nullable = false, unique = true, length = 255)
    private String login;

    @OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
    @OrderBy("id ASC")
    private List<Account> accountList = new ArrayList<>();

    /**
     * Конструктор для Hibernate.
     */
    public User() {
    }

    /**
     * @return идентификатор пользователя или {@code null}, пока он не сохранен
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id идентификатор пользователя
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return логин
     */
    public String getLogin() {
        return login;
    }

    /**
     * @param login логин, уникальный с учётом регистра
     */
    public void setLogin(String login) {
        this.login = login;
    }

    /**
     * Живая коллекция счетов. Её подменяет Hibernate, поэтому наружу отдаётся само поле.
     *
     * @return счета пользователя в порядке id
     */
    public List<Account> getAccountList() {
        return accountList;
    }

    /**
     * Заменяет список счетов. {@code null} превращается в пустой список.
     *
     * @param accountList счета пользователя
     */
    public void setAccountList(List<Account> accountList) {
        this.accountList = accountList == null ? new ArrayList<>() : accountList;
    }

    /**
     * @return краткое описание пользователя и его счетов
     */
    @Override
    public String toString() {
        return "User{id=" + id + ", login='" + login + "', accounts=" + accountList + "}";
    }
}