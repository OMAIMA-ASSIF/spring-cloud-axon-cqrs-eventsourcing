package net.omaima.springcloudaxoncqrseventsourcing.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.omaima.springcloudaxoncqrseventsourcing.commands.enums.AccountStatus;

@Getter
@AllArgsConstructor
public class AccountStatusUpdatedEvent {
    private String accountId;
    private AccountStatus status;
}
