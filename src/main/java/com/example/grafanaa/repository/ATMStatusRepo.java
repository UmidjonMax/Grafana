package com.example.grafanaa.repository;

import com.example.grafanaa.entity.ATMStatus;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ATMStatusRepo extends CrudRepository<ATMStatus, Integer> {

}
