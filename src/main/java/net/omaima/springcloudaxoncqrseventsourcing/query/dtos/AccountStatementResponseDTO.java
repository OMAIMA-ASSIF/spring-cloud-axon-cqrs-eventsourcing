package net.omaima.springcloudaxoncqrseventsourcing.query.dtos;

import net.omaima.springcloudaxoncqrseventsourcing.query.entities.Account;
import net.omaima.springcloudaxoncqrseventsourcing.query.entities.AccountOperation;

import java.util.List;

public record AccountStatementResponseDTO(Account account, List<AccountOperation> operations) {

}
