package fr.eni.conference.dal;

import fr.eni.conference.bo.Personne;

import java.util.List;

public interface PersonneRepository {

    public Personne ajouter(Personne personne);

    public List<Personne> getInscrits();

    public int getNombreInscrits();
}
