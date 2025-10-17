package com.parcial.dos.parcialdos.account.service;

import java.util.List;
import java.util.stream.Collectors;
import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.parcial.dos.parcialdos.account.entity.Account;
import com.parcial.dos.parcialdos.account.dto.AccountRequestDTO;
import com.parcial.dos.parcialdos.account.dto.AccountResponseDTO;
import com.parcial.dos.parcialdos.account.dto.AccountOwnerBalanceDTO;
import com.parcial.dos.parcialdos.account.repository.AccountRepository;

@Service
public class AccountServiceImpl implements IAccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public AccountResponseDTO create(AccountRequestDTO request) {
        Account account = new Account(
            request.getNumeroCuenta(),
            request.getDueno(),
            request.getBalanceActual(),
            true
        );
        account = accountRepository.save(account);
        return new AccountResponseDTO(account);
    }

    @Override
    public List<AccountResponseDTO> getAll() {
        return accountRepository.findAll()
            .stream()
            .map(AccountResponseDTO::new)
            .collect(Collectors.toList());
    }

    @Override
    public AccountResponseDTO getById(Long id) {
        return accountRepository.findById(id)
            .map(AccountResponseDTO::new)
            .orElse(null);
    }

    @Override
    public String update(Long id, AccountRequestDTO request) {
        return accountRepository.findById(id).map(account -> {
            BigDecimal balanceAnterior = account.getBalanceActual() == null ? BigDecimal.ZERO : account.getBalanceActual();
            BigDecimal nuevoBalance = request.getBalanceActual() == null ? BigDecimal.ZERO : request.getBalanceActual();

            account.setDueno(request.getDueno());
            account.setBalanceActual(nuevoBalance);
            accountRepository.save(account);

            String anteriorForm = balanceAnterior.setScale(2, RoundingMode.HALF_EVEN).toString();
            String actualForm = nuevoBalance.setScale(2, RoundingMode.HALF_EVEN).toString();

            return String.format("La cuenta %s fue actualizada: balanceAnterior=%s, balanceActual=%s",
                    account.getNumeroCuenta(), anteriorForm, actualForm);
        }).orElse("Cuenta no encontrada");
    }

    @Override
    public void delete(Long id) {
        accountRepository.deleteById(id);
    }

    @Override
    public AccountOwnerBalanceDTO findByNumeroCuenta(String numeroCuenta) {
        return accountRepository.findByNumeroCuenta(numeroCuenta)
            .map(acc -> new AccountOwnerBalanceDTO(acc.getDueno(), acc.getBalanceActual()))
            .orElse(null);
    }
}
