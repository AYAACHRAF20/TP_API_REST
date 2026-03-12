package com.fstm.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fstm.jpa.entities.Produit;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long>{
	
}
