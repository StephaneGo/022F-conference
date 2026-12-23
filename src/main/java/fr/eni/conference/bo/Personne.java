package fr.eni.conference.bo;

import java.util.Objects;

public class Personne {
    private Integer noPersonne;
    private String prenom;
    private String nom;

    public Personne(String prenom, String nom){
        this.nom = nom;
        this.prenom = prenom;
    }
    public Personne(int noPersonne, String prenom, String nom){
        this(prenom, nom);
        this.noPersonne = noPersonne;
    }

    public Integer getNoPersonne() {
        return noPersonne;
    }

    public void setNoPersonne(Integer noPersonne) {
        this.noPersonne = noPersonne;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Personne personne)) return false;
        return Objects.equals(noPersonne, personne.noPersonne) && Objects.equals(prenom, personne.prenom) && Objects.equals(nom, personne.nom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(noPersonne, prenom, nom);
    }
}

