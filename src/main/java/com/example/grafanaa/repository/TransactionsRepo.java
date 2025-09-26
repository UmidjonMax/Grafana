package com.example.grafanaa.repository;

import com.example.grafanaa.entity.Transactions;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionsRepo extends CrudRepository<Transactions, Integer> {
}
