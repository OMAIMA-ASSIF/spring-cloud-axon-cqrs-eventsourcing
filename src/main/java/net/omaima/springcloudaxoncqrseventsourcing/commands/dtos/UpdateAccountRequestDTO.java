package net.omaima.springcloudaxoncqrseventsourcing.commands.dtos;

import net.omaima.springcloudaxoncqrseventsourcing.commands.enums.AccountStatus;

public record UpdateAccountRequestDTO(String accountId, AccountStatus status) {
}
