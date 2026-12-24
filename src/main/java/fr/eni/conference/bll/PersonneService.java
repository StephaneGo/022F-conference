package fr.eni.conference.bll;

import fr.eni.conference.bo.Personne;

import java.util.List;

public interface PersonneService {
    public static final int NB_PLACES = 5;
    public Personne ajouter(Personne personne);
    public List<Personne> getInscrits();
}
