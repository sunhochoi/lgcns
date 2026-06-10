package org.example;

import java.math.BigDecimal;

public class MonthAccount extends Account{
    public  void mature(Account account){
        transfer(freeAccount, this.balance);
        this.balance = BigDecimal.ZERO;
    }
}
