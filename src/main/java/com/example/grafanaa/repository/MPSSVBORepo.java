package com.example.grafanaa.repository;

import com.example.grafanaa.entity.ATMStatus;
import com.example.grafanaa.entity.MPSSVBO;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MPSSVBORepo extends CrudRepository<MPSSVBO, Integer> {

}
