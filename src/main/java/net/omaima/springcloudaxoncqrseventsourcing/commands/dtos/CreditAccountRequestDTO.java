package net.omaima.springcloudaxoncqrseventsourcing.commands.dtos;

public record CreditAccountRequestDTO(String accountId,double amount, String currency) {
}