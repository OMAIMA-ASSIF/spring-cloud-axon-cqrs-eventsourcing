package net.omaima.springcloudaxoncqrseventsourcing.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.omaima.springcloudaxoncqrseventsourcing.commands.commands.AddAccountCommand;
import net.omaima.springcloudaxoncqrseventsourcing.commands.enums.AccountStatus;
import net.omaima.springcloudaxoncqrseventsourcing.events.AccountCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggrerate {
    @AggregateIdentifier //pour n etre pas null
    private String accountId;
    private double balance;
    private AccountStatus status;

    //pour axon
    public AccountAggrerate(){}

    //pour verifier les regles metiers
    @CommandHandler
    public AccountAggrerate(AddAccountCommand command){
        log.info("################### AccountCommand recieved ###################");
        //fonction de decision
        if(command.getInitialBalance()<=0) throw new IllegalArgumentException("Balance must be positive");
        AggregateLifecycle.apply(new AccountCreatedEvent(
                command.getId(),
                command.getInitialBalance(),
                AccountStatus.CREATED,
                command.getCurrency()
        ));
    }

    //apres que l evenement est genere on doit modifier l etat de l application
    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("################### AccountCreatedEvent occured ###################");
        //recupere l etat de l aggregat
        this.accountId = event.getAccountId();
        this.balance = event.getInitialBalance();
        this.status = event.getStatus();
    }
}
