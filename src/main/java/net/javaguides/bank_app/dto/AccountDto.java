package net.javaguides.bank_app.dto;


import lombok.Data;

@Data
public class AccountDto {
    private Long id;
    private  String AccountHolderName;
    private  String AccountNumber;
    private  String AccountType;
    private double balance;
    public Long getId() {
        return id;
    }
}
