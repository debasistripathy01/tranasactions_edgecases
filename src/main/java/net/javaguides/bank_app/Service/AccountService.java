package net.javaguides.bank_app.Service;

import net.javaguides.bank_app.Entity.Account;
import net.javaguides.bank_app.dto.AccountDto;

public interface AccountService {
    AccountDto CreateAccount(AccountDto accountDto);
}
