package com.example.grafanaa.repository;

import com.example.grafanaa.entity.Stat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface statRepo extends JpaRepository<Stat, Integer> {

}
