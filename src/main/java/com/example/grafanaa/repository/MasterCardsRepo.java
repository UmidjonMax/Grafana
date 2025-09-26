package com.example.grafanaa.repository;

import com.example.grafanaa.entity.ATMStatus;
import com.example.grafanaa.entity.MasterCards;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MasterCardsRepo extends CrudRepository<MasterCards, Integer> {
    @Transactional
    @Modifying
    @Query("update MasterCards set success =?1 where id = 1")
    public void updateMasterCards(int success);
}
