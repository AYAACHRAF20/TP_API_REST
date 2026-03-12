package com.fstm.jpa.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fstm.jpa.entities.Produit;
import com.fstm.jpa.repositories.ProduitRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class ProduitService {

    @Autowired
    private ProduitRepository produitRepository;

    // Récupérer tous les produits
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    // Récupérer un produit par ID
    public Produit getProduitById(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produit not found with id: " + id));
    }

    // Créer un nouveau produit
    public Produit createProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    // Modifier un produit existant
    public Produit updateProduit(Long id, Produit newProduit) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produit not found with id: " + id));
        produit.setNom(newProduit.getNom());
        produit.setPrix(newProduit.getPrix());
        return produitRepository.save(produit);
    }

    // Supprimer un produit
    public void deleteProduit(Long id) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produit not found with id: " + id));
        produitRepository.delete(produit);
    }
}