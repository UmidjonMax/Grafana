package com.example.grafanaa.repository;

import com.example.grafanaa.entity.VirtualCards;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VirtualCardsRepo extends CrudRepository<VirtualCards, Integer> {

}
