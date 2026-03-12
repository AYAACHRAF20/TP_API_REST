package com.fstm.jpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

// Lombok @Data génère automatiquement les méthodes toString, equals, hashCode, getters et setters
@Data
// Lombok @NoArgsConstructor génère un constructeur sans arguments
@NoArgsConstructor
// Lombok @AllArgsConstructor génère un constructeur avec tous les arguments
@AllArgsConstructor
// Lombok @ToString génère automatiquement la méthode toString
@ToString
// JPA @Entity indique que cette classe est une entité persistante
@Entity
// JPA @Table spécifie le nom de la table dans la base de données
@Table(name = "produits")
public class Produit {

    // JPA @Id indique que cette propriété est une clé primaire
    @Id
    // JPA @GeneratedValue spécifie la stratégie de génération de la clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // JPA @Column spécifie le nom de la colonne dans la table
    @Column(name = "ID_PRODUIT")
    Integer id;

    // JPA @Column spécifie le nom de la colonne dans la table
    @Column(name = "NOM_PRODUIT")
    String nom;

    // Cette propriété sera automatiquement mappée à une colonne dans la table
    Double prix;
}