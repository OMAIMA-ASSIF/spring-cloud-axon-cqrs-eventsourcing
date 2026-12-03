package net.omaima.springcloudaxoncqrseventsourcing.query.handlers;

import net.omaima.springcloudaxoncqrseventsourcing.query.entities.Account;
import net.omaima.springcloudaxoncqrseventsourcing.query.queries.GetAllAccountsQuery;
import net.omaima.springcloudaxoncqrseventsourcing.query.repository.AccountOperationRepository;
import net.omaima.springcloudaxoncqrseventsourcing.query.repository.AccountRepository;
import org.axonframework.queryhandling.QueryHandler;

import java.util.List;

public class AccountQueryHandler {
    private AccountRepository accountRepository;
    private AccountOperationRepository operationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, AccountOperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }

    @QueryHandler
    public List<Account> on(GetAllAccountsQuery query){
        return accountRepository.findAll();
    }
}
