package net.omaima.springcloudaxoncqrseventsourcing.commands.dtos;

public record DebitAccountRequestDTO(String accountId,double amount, String currency) {

}
