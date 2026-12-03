package net.omaima.springcloudaxoncqrseventsourcing.query.repository;

import net.omaima.springcloudaxoncqrseventsourcing.query.entities.Account;
import net.omaima.springcloudaxoncqrseventsourcing.query.entities.AccountOperation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> {
    List<AccountOperation> findByAccountId(String id);
}
