package com.example.grafanaa.repository;

import com.example.grafanaa.entity.ATMStatus;
import com.example.grafanaa.entity.NetStat;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NetStatRepo extends CrudRepository<NetStat, Integer> {
    @Transactional
    @Modifying
    @Query("update NetStat set opStat =?2 where id =?1")
    public void updateNetStat(int id, int opStat);

    @Transactional
    @Modifying
    @Query("update NetStat set timeouts =?2 where id =?1")
    public void updateNetStatTimeout(int id, int timeouts);
}
