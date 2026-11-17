package net.omaima.springcloudaxoncqrseventsourcing.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.omaima.springcloudaxoncqrseventsourcing.commands.enums.AccountStatus;
//<=> record d ou pas besoin de @Getter et @NoArgsConstructor car record est immutable

@Getter @AllArgsConstructor
public class AccountCreatedEvent {
    private String accountId;
    private double initialBalance;
    private AccountStatus status;
    private String currency;


}
