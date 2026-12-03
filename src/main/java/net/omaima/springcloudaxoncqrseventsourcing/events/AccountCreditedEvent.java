package net.omaima.springcloudaxoncqrseventsourcing.events;


import lombok.AllArgsConstructor;
import lombok.Getter;
import net.omaima.springcloudaxoncqrseventsourcing.commands.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountCreditedEvent {
    private String accountId;
    private double amount;
    private String currency;
}
