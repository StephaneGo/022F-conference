package fr.eni.conference.dal;

import fr.eni.conference.bo.Personne;

import java.util.ArrayList;
import java.util.List;

public class PersonneRepositoryImpl implements PersonneRepository{

    private List<Personne> personnes;
    private int indexNoPersonne=1;

    public PersonneRepositoryImpl(){
        personnes = new ArrayList<>();
    }

    @Override
    public Personne ajouter(Personne personne) {
        personne.setNoPersonne(indexNoPersonne);
        personnes.add(personne);
        indexNoPersonne++;
        return personne;
    }
}
