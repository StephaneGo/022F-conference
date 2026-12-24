package fr.eni.conference.dal;

import fr.eni.conference.bo.Personne;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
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

    @Override
    public List<Personne> getInscrits() {
        return personnes;
    }

    public int getNombreInscrits(){
        return personnes.size();
    }
}
