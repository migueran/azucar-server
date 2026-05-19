package com.mrando.azucardj.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.mrando.azucardj.model.Network;

@Repository
public interface NetworksRepository extends JpaRepository<Network, Integer> {
  @Query("SELECT n FROM Network n WHERE n.name = :name")
  Optional<Network> findByName(String name);

}
