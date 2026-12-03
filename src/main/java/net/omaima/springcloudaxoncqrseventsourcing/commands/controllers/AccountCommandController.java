package net.omaima.springcloudaxoncqrseventsourcing.commands.controllers;

import net.omaima.springcloudaxoncqrseventsourcing.commands.commands.AddAccountCommand;
import net.omaima.springcloudaxoncqrseventsourcing.commands.commands.CreditAccountCommand;
import net.omaima.springcloudaxoncqrseventsourcing.commands.commands.DebitAccountCommand;
import net.omaima.springcloudaxoncqrseventsourcing.commands.commands.UpdateAccountStatusCommand;
import net.omaima.springcloudaxoncqrseventsourcing.commands.dtos.AddNewAccountRequestDTO;
import net.omaima.springcloudaxoncqrseventsourcing.commands.dtos.CreditAccountRequestDTO;
import net.omaima.springcloudaxoncqrseventsourcing.commands.dtos.DebitAccountRequestDTO;
import net.omaima.springcloudaxoncqrseventsourcing.commands.dtos.UpdateAccountRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {
    private CommandGateway commandGateway;

    public AccountCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    //se fait de maniere asynchrone
    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountRequestDTO request) {
        CompletableFuture<String> response= commandGateway.send(new AddAccountCommand(
                UUID.randomUUID().toString(),
                request.initialBalance(),
                request.currency()
        ));
        return response;
    }

    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(@RequestBody CreditAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new CreditAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return response;
    }

    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(@RequestBody DebitAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new DebitAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return response;
    }

    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateStatus(@RequestBody UpdateAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new UpdateAccountStatusCommand(
                request.accountId(),
                request.status()
        ));
        return response;
    }



    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception e){
        return e.getMessage();
    }


}