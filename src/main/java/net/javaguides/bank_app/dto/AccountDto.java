package net.javaguides.bank_app.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AccountDto {
    private Long id;
    private  String accountHolderName;
    private  String accountNumber;
    private  String accountType;
    private double balance;
//    public Long getId() {
//        return id;
//    }
}
