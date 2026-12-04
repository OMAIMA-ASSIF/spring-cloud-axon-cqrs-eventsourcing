package net.omaima.springcloudaxoncqrseventsourcing.query.handlers;

import lombok.extern.slf4j.Slf4j;
import net.omaima.springcloudaxoncqrseventsourcing.enums.OperationType;
import net.omaima.springcloudaxoncqrseventsourcing.events.*;
import net.omaima.springcloudaxoncqrseventsourcing.query.entities.Account;
import net.omaima.springcloudaxoncqrseventsourcing.query.entities.AccountOperation;
import net.omaima.springcloudaxoncqrseventsourcing.query.repository.AccountOperationRepository;
import net.omaima.springcloudaxoncqrseventsourcing.query.repository.AccountRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AccountEventHandler {
    private AccountRepository accountRepository;
    private AccountOperationRepository operationRepository;
    private QueryUpdateEmitter queryUpdateEmiter;


    public AccountEventHandler(AccountRepository accountRepository, AccountOperationRepository operationRepository, QueryUpdateEmitter queryUpdateEmiter) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
        this.queryUpdateEmiter = queryUpdateEmiter;
    }

    @EventHandler
    public void on(AccountCreatedEvent event, EventMessage eventMessage){
        log.info("============ Query Side AccountCreatedEvent Recieved ============");
        Account account = Account.builder()
                .id(event.getAccountId())
                .balance(event.getInitialBalance())
                .status(event.getStatus())
                .createdAt(eventMessage.getTimestamp())
                .build();
        accountRepository.save(account);
    }

    @EventHandler
    public void on (AccountActivatedEvent event){
        log.info("============ Query Side AccountActivatedEvent Recieved ============");

        Account account = accountRepository.findById(event.getAccountId()).get();
        account.setStatus(event.getStatus());
        accountRepository.save(account);
    }

    @EventHandler
    public void on (AccountStatusUpdatedEvent event){
        log.info("============ Query Side AccountStatusUpdatedEvent Recieved ============");

        Account account = accountRepository.findById(event.getAccountId()).get();
        account.setStatus(event.getStatus());
        accountRepository.save(account);
    }

    @EventHandler
    public void on (AccountDebitedEvent event, EventMessage eventMessage){
        log.info("============ Query Side AccountDebitedEvent Recieved ============");

        Account account = accountRepository.findById(event.getAccountId()).get();
        AccountOperation accountOperation = AccountOperation.builder()
                .amount(event.getAmount())
                .date(eventMessage.getTimestamp())
                .type(OperationType.DEBIT)
                .currency(event.getCurrency())
                .account(account)
                .build();
        operationRepository.save(accountOperation);
        account.setBalance(account.getBalance()-accountOperation.getAmount());
        accountRepository.save(account);
        queryUpdateEmiter.emit(e->true, accountOperation);
    }


    @EventHandler
    public void on (AccountCreditedEvent event, EventMessage eventMessage){
        log.info("============ Query Side AccountCreditedEvent Recieved ============");

        Account account = accountRepository.findById(event.getAccountId()).get();
        AccountOperation accountOperation = AccountOperation.builder()
                .amount(event.getAmount())
                .date(eventMessage.getTimestamp())
                .type(OperationType.CREDIT)
                .currency(event.getCurrency())
                .account(account)
                .build();
        operationRepository.save(accountOperation);
        account.setBalance(account.getBalance()+accountOperation.getAmount());
        accountRepository.save(account);
        queryUpdateEmiter.emit(e->true, accountOperation);
    }
}
