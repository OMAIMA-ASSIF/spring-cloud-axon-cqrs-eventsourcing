package net.omaima.springcloudaxoncqrseventsourcing.commands.dtos;

import net.omaima.springcloudaxoncqrseventsourcing.enums.AccountStatus;

public record UpdateAccountRequestDTO(String accountId, AccountStatus status) {
}
