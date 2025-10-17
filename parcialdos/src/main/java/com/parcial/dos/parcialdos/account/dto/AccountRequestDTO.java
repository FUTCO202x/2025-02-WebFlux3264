package com.parcial.dos.parcialdos.account.dto;

import java.math.BigDecimal;

public class AccountRequestDTO {
    
    private String AccountNumber;
    private String dueno;
    private BigDecimal balanceActual;

    public AccountRequestDTO() {
    }

    public AccountRequestDTO(String accountNumber, String dueno, BigDecimal balanceActual) {
        AccountNumber = accountNumber;
        this.dueno = dueno;
        this.balanceActual = balanceActual;
    }

    public String getDueno() {
        return dueno;
    }

    public void setDueno(String dueno) {
        this.dueno = dueno;
    }

    public BigDecimal getBalanceActual() {
        return balanceActual;
    }

    public void setBalanceActual(BigDecimal balanceActual) {
        this.balanceActual = balanceActual;
    }

    public String getAccountNumber() {
        return AccountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        AccountNumber = accountNumber;
    }

}
