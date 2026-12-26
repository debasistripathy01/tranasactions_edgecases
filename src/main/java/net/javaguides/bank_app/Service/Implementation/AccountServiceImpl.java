package net.javaguides.bank_app.Service.Implementation;


import net.javaguides.bank_app.Entity.Account;
import net.javaguides.bank_app.Repository.AccountRepository;
import net.javaguides.bank_app.Service.AccountService;
import net.javaguides.bank_app.dto.AccountDto;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {
    private AccountRepository accountRepository;


    @Override
    public Account CreateAccount(AccountDto accountDto) {
        return null;
    }
}
