package fr.eni.conference.exceptions;

public class CompletException extends  RuntimeException{

    @Override
    public String getMessage() {
        return "Inscription impossible. La conférence affiche COMPLET";
    }
}
