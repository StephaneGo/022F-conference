package fr.eni.conference.bll;

import fr.eni.conference.bo.Personne;
import fr.eni.conference.dal.PersonneRepository;
import fr.eni.conference.dal.PersonneRepositoryImpl;
import fr.eni.conference.exceptions.CompletException;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonneServiceImpl implements PersonneService {

    private PersonneRepository personneRepository;

    public PersonneServiceImpl(PersonneRepository personneRepository){
        this.personneRepository = personneRepository;
    }

    @Override
    public Personne ajouter(Personne personne) {

        if(personneRepository.getNombreInscrits()==PersonneService.NB_PLACES){
            throw new CompletException();
        }

        return personneRepository.ajouter(personne);
    }

    @Override
    public List<Personne> getInscrits() {
        return personneRepository.getInscrits();
    }
}
