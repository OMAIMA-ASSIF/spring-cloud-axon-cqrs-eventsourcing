package net.omaima.springcloudaxoncqrseventsourcing.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.omaima.springcloudaxoncqrseventsourcing.commands.commands.AddAccountCommand;
import net.omaima.springcloudaxoncqrseventsourcing.commands.commands.CreditAccountCommand;
import net.omaima.springcloudaxoncqrseventsourcing.commands.commands.DebitAccountCommand;
import net.omaima.springcloudaxoncqrseventsourcing.commands.commands.UpdateAccountStatusCommand;
import net.omaima.springcloudaxoncqrseventsourcing.commands.enums.AccountStatus;
import net.omaima.springcloudaxoncqrseventsourcing.events.*;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggrerate {
    @AggregateIdentifier //pour n'etre pas null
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
        AggregateLifecycle.apply(new AccountActivatedEvent(
                command.getId(),
                AccountStatus.ACTIVATED
        ));
    }



    //apres que l evenement est genere on doit modifier l etat de l application
    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("################### AccountCreatedEvent occured ###################");
        this.accountId = event.getAccountId();
        this.balance = event.getInitialBalance();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(AccountActivatedEvent event){
        log.info("################### AccountActivatedEvent occured ###################");
        this.accountId = event.getAccountId();
        this.status = event.getStatus();
    }

    //credit account :
    @CommandHandler
    public void handle(CreditAccountCommand command){
        log.info("################### CreditCommand recieved ###################");
        //fonction de decision
        if(!status.equals(AccountStatus.ACTIVATED)) throw new RuntimeException("The account "+command.getId()+ "is not activated");
        if(command.getAmount()<=0) throw new IllegalArgumentException("Amount must be positive");
        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @EventSourcingHandler
    public void on(AccountCreditedEvent event){
        log.info("############## AccountCreditedEvent occured ##############");
        this.accountId = event.getAccountId();
        this.balance= this.balance + event.getAmount();
    }

    @CommandHandler
    public void handle(DebitAccountCommand command){
        log.info("################### CreditCommand recieved ###################");
        //fonction de decision
        if(!status.equals(AccountStatus.ACTIVATED)) throw new RuntimeException("The account "+command.getId()+ "is not activated");
        if(command.getAmount()>balance) throw new IllegalArgumentException("Balance not suffisant");
        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @EventSourcingHandler
    public void on(AccountDebitedEvent event){
        log.info("############## AccountDebitedEvent occured ##############");
        this.accountId = event.getAccountId();
        this.balance= this.balance - event.getAmount();
    }

    @CommandHandler
    public void handle(UpdateAccountStatusCommand command){
        log.info("################### UpdateAccountStatusCommand recieved ###################");
        //fonction de decision
        if(command.getStatus()==status) throw new RuntimeException("This account "+command.getId()+ "is already " + command.getStatus());
        AggregateLifecycle.apply(new AccountStatusUpdatedEvent(
                command.getId(),
                command.getStatus()
        ));
    }

    @EventSourcingHandler
    public void on(AccountStatusUpdatedEvent event){
        log.info("############## AccountStatusUpdatedEvent occured ##############");
        this.accountId = event.getAccountId();
        this.status = event.getStatus();
    }

}
