package net.javaguides.bank_app.Repository;


import net.javaguides.bank_app.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
