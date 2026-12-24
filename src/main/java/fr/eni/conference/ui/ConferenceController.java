package fr.eni.conference.ui;

import fr.eni.conference.bll.PersonneService;
import fr.eni.conference.bo.Personne;
import fr.eni.conference.dal.PersonneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ConferenceController {



    private PersonneService personneService;

    public ConferenceController( PersonneService personneService){
        this.personneService = personneService;
    }

    @GetMapping({"/", "/inscriptions"})
    public String afficherAccueil(){
        return "inscriptions";
    }

    @PostMapping("/ajouterInscription")
    public String ajouterInscription(@RequestParam String nom, @RequestParam String prenom){
        Personne personneRecue = new Personne(prenom, nom);

        Personne newPersonne = personneService.ajouter(personneRecue);

        return "inscriptions";
    }
}
