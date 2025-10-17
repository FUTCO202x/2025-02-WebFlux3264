package com.parcial.dos.parcialdos.account.dto;

import java.math.BigDecimal;

public class AccountResponseDTO {

    private Long id;
    private String accountNumber;
    private String dueno;
    private BigDecimal balanceActual;

    public AccountResponseDTO() {
    }

    public AccountResponseDTO(Long id, String accountNumber, String dueno, BigDecimal balanceActual) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.dueno = dueno;
        this.balanceActual = balanceActual;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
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

    
    

}
