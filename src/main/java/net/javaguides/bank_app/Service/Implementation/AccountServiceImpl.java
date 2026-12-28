package net.javaguides.bank_app.Service.Implementation;


import net.javaguides.bank_app.Entity.Account;
import net.javaguides.bank_app.Repository.AccountRepository;
import net.javaguides.bank_app.Service.AccountService;
import net.javaguides.bank_app.dto.AccountDto;
import net.javaguides.bank_app.mapper.AccountMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {
    private AccountRepository accountRepository;



    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }


    @Override
    public AccountDto CreateAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }
}
