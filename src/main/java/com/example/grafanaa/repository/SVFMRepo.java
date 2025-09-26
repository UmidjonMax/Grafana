package com.example.grafanaa.repository;

import com.example.grafanaa.entity.ATMStatus;
import com.example.grafanaa.entity.SVFM;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SVFMRepo extends CrudRepository<SVFM, Integer> {

}
