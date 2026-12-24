package fr.eni.conference.ui;

import fr.eni.conference.bll.PersonneService;
import fr.eni.conference.bo.Personne;
import fr.eni.conference.dal.PersonneRepository;
import fr.eni.conference.exceptions.CompletException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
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
    public String afficherAccueil(Model modele){
        List<Personne> inscrits = personneService.getInscrits();
        modele.addAttribute("nbInscrits", inscrits.size());
        modele.addAttribute("inscrits", inscrits);
        return "inscriptions";
    }

    @PostMapping("/ajouterInscription")
    public String ajouterInscription(@RequestParam String nom, @RequestParam String prenom, Model modele){
        Personne personneRecue = new Personne(prenom, nom);

        try {
            Personne newPersonne = personneService.ajouter(personneRecue);

        }catch(CompletException completException){
            modele.addAttribute("erreur", completException);
        }

        List<Personne> inscrits = personneService.getInscrits();
        modele.addAttribute("nbInscrits", inscrits.size());
        modele.addAttribute("inscrits", inscrits);

        return "/inscriptions";
    }
}
