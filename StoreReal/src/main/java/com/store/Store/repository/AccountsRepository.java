package com.store.Store.repository;

import com.store.Store.account.accounts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountsRepository extends JpaRepository<accounts, Integer> {
    Optional<accounts> findByName(String name);
}
