package at.ac.quizmaker;

public class Frage {
    private final String titel;
    private final String frage;
    private final String[] antworten;
    private final int richtigeAntwort;

    public Frage(String titel, String frage, String[] antworten, int richtigeAntwort) {
        this.titel = titel;
        this.frage = frage;
        this.antworten = antworten;
        this.richtigeAntwort = richtigeAntwort;
    }

    public String getTitel() {return titel;}

    public String getFrage() {
        return frage;
    }

    public String[] getAntworten() {
        return antworten;
    }

    public int getRichtigeAntwort() {
        return richtigeAntwort;
    }
}
