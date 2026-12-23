package fr.eni.conference.ui;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ConferenceController {

    @GetMapping({"/", "/inscriptions"})
    public String afficherAccueil(){
        return "inscriptions";
    }

}
