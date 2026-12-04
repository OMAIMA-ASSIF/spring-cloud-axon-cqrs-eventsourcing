package net.omaima.springcloudaxoncqrseventsourcing.query.handlers;

import net.omaima.springcloudaxoncqrseventsourcing.query.dtos.AccountStatementResponseDTO;
import net.omaima.springcloudaxoncqrseventsourcing.query.entities.Account;
import net.omaima.springcloudaxoncqrseventsourcing.query.entities.AccountOperation;
import net.omaima.springcloudaxoncqrseventsourcing.query.queries.GetAccountStatementQuery;
import net.omaima.springcloudaxoncqrseventsourcing.query.queries.GetAllAccountsQuery;
import net.omaima.springcloudaxoncqrseventsourcing.query.queries.WatchEventQuery;
import net.omaima.springcloudaxoncqrseventsourcing.query.repository.AccountOperationRepository;
import net.omaima.springcloudaxoncqrseventsourcing.query.repository.AccountRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.axonframework.queryhandling.QueryUpdateEmitter;

import java.util.List;

public class AccountQueryHandler {
    private AccountRepository accountRepository;
    private AccountOperationRepository operationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, AccountOperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }

    @QueryHandler
    public AccountStatementResponseDTO on(GetAccountStatementQuery query){
        Account account = accountRepository.findById(query.getAccountId()).get();
        List<AccountOperation> operations = operationRepository.findByAccountId(query.getAccountId());
        return new AccountStatementResponseDTO(account, operations);
    }

    @QueryHandler
    public AccountOperation on(WatchEventQuery query){
        return AccountOperation.builder().build();
    }
}
