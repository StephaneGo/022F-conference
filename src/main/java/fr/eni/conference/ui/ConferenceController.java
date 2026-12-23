package fr.eni.conference.ui;

import fr.eni.conference.bll.PersonneService;
import fr.eni.conference.bo.Personne;
import fr.eni.conference.dal.PersonneRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ConferenceController {
    private PersonneService personneService;

    public ConferenceController(PersonneService personneService){
        this.personneService = personneService;
    }

    @GetMapping({"/", "/inscriptions"})
    public String afficherAccueil(){
        return "inscriptions";
    }

    @PostMapping("/ajouterInscription")
    public String ajouterInscription(Personne personne){

        Personne newPersonne = personneService.ajouter(personne);

        return "inscriptions";
    }
}
