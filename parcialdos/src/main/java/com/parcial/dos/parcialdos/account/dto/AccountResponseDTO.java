package com.parcial.dos.parcialdos.account.dto;

import java.math.BigDecimal;

import com.parcial.dos.parcialdos.account.entity.Account;

public class AccountResponseDTO {
    private Long id;
    private String numeroCuenta;
    private String dueno;
    private BigDecimal balanceActual;
    private Boolean active;

    public AccountResponseDTO(Account account) {
        this.id = account.getId();
        this.numeroCuenta = account.getNumeroCuenta();
        this.dueno = account.getDueno();
        this.balanceActual = account.getBalanceActual();
        this.active = account.getActiva();
    }

    public Long getId() { return id; }
    public String getNumeroCuenta() { return numeroCuenta; }
    public String getDueno() { return dueno; }
    public BigDecimal getBalanceActual() { return balanceActual; }
    public Boolean getActive() { return active; }
}
