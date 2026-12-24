package fr.eni.conference;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ConferenceApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(ConferenceApplication.class, args);

    }

}
