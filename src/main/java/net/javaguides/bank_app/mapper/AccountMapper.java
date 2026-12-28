package net.javaguides.bank_app.mapper;

import net.javaguides.bank_app.Entity.Account;
import net.javaguides.bank_app.dto.AccountDto;

public class  AccountMapper {
    public static Account mapToAccount(AccountDto accountDto) {
        Account account = new Account(
        accountDto.getId(),
        accountDto.getAccountHolderName(),
        accountDto.getAccountNumber(),
        accountDto.getAccountType(),
        accountDto.getBalance()
        );
        return account;
    };
     public static AccountDto mapToAccountDto(Account account){
            AccountDto accountDto = new AccountDto(
                    account.getId(),
                    account.getAccountHolderName(),
                    account.getAccountNumber(),
                    account.getAccountType(),
                    account.getBalance()
            );
            return accountDto;
     }
}
