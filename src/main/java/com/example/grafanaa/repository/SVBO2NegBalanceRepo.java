package com.example.grafanaa.repository;

import com.example.grafanaa.entity.ATMStatus;
import com.example.grafanaa.entity.SVBO2NegBalance;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SVBO2NegBalanceRepo extends CrudRepository<SVBO2NegBalance, Integer> {

    @Transactional
    @Modifying
    @Query("update SVBO2NegBalance set max =?1 where id = 1")
    void updateNegBalance(int max);
}
