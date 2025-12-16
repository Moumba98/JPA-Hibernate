package DAO;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "VOITURE") // 

public class Voiture {

	
	@Id // Clé primaire
    @Column(name = "immatri", length = 20)
    private String immatri;

    @Column(name = "marque")
    private String marque;

    @Column(name = "modele")
    private String modele;

    @Column(name = "etat")
    private String etat; // Ex: "Neuf", "Occasion"

    // Constructeur par défaut (obligatoire pour JPA)
    public Voiture() {
    }

    // Constructeur complet
    public Voiture(String immatri, String marque, String modele, String etat) {
        this.immatri = immatri;
        this.marque = marque;
        this.modele = modele;
        this.etat = etat;
    }

    // Getters
    public String getImmatri() {
        return immatri;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public String getEtat() {
        return etat;
    }

    // Setters (essentiels pour les mises à jour)
    public void setImmatri(String immatri) {
        this.immatri = immatri;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    @Override
    public String toString() {
        return "Voiture [immatri=" + immatri + ", marque=" + marque + ", modele=" + modele + ", etat=" + etat + "]";
    }
	
	
}
