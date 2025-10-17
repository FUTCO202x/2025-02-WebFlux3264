package com.parcial.dos.parcialdos.account.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parcial.dos.parcialdos.account.repository.AccountRepository;
import com.parcial.dos.parcialdos.account.dto.AccountOwnerBalanceDTO;
import com.parcial.dos.parcialdos.account.dto.AccountRequestDTO;
import com.parcial.dos.parcialdos.account.dto.AccountResponseDTO;
import com.parcial.dos.parcialdos.account.entity.Account;

@Service
public class AccountService implements IAccountService {

    @Autowired
    private AccountRepository repository;

    @Override
    public AccountResponseDTO create(AccountRequestDTO dto) {
        Account account = new Account();
        account.setAccountNumber(dto.getAccountNumber());
        account.setOwnerName(dto.getDueno());
        account.setBalance(dto.getBalanceActual());

        account = repository.save(account);

        AccountResponseDTO response = new AccountResponseDTO();
        response.setId(account.getId());
        response.setAccountNumber(account.getAccountNumber());
        response.setDueno(account.getOwnerName());
        response.setBalanceActual(account.getBalance());

        return response;
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public AccountOwnerBalanceDTO findByNumeroCuenta(String numeroCuenta) {
        return repository.findByAccountNumber(numeroCuenta)
                .map(a -> new AccountOwnerBalanceDTO(a.getOwnerName(), a.getBalance()))
                .orElse(null);
    }

    @Override
    public List<AccountResponseDTO> getAll() {
        return repository.findAll().stream().map(a -> {
            AccountResponseDTO dto = new AccountResponseDTO();
            dto.setId(a.getId());
            dto.setAccountNumber(a.getAccountNumber());
            dto.setDueno(a.getOwnerName());
            dto.setBalanceActual(a.getBalance());
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public AccountResponseDTO getById(Long id) {
        return repository.findById(id).map(a -> {
            AccountResponseDTO dto = new AccountResponseDTO();
            dto.setId(a.getId());
            dto.setAccountNumber(a.getAccountNumber());
            dto.setBalanceActual(a.getBalance());
            dto.setDueno(a.getOwnerName());
            return dto;
        }).orElse(null);
    }

    @Override
    public String update(Long id, AccountRequestDTO request) {
        return repository.findById(id).map(account -> {
            BigDecimal oldBalance = account.getBalance();
            BigDecimal newBalance = request.getBalanceActual();
            account.setBalance(newBalance);
            repository.save(account);
            return String.format("La cuenta %s fue actualizada. Saldo anterior: %s, nuevo saldo: %s",
                    account.getAccountNumber(), oldBalance, newBalance);
        }).orElse("Cuenta no encontrada");
    }
}
