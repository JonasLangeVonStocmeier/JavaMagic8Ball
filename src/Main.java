import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        int anzahl = leseAnzahl();

        String[] antworten = leseAntworten(anzahl);

        String antwort = "";
        boolean neueFrage = true;
        while (neueFrage) {
            String eingabe = JOptionPane.showInputDialog(antwort + "Möchtest du eine Frage stellen?");

            if (eingabe == null || eingabe == ""){
                neueFrage = false;
            } else {
                 antwort = antworten[zufallsZahl(0, antworten.length - 1)];
            }
        }


    }

    public static int leseAnzahl()  {

        boolean eingabeOk = false;

        int gewandelt = 0;

        while (!eingabeOk) {
            String eingabe = JOptionPane.showInputDialog("Bitte gib die Anzahl der Antworten ein");

            eingabeOk = true;
            try {
                gewandelt = Integer.parseInt(eingabe);

                if (gewandelt <= 0) {
                    eingabeOk = false;
                }
            } catch (Exception exception){
                eingabeOk = false;
            }
        }
        return gewandelt;
    }

    public static String[] leseAntworten(int anzahl){
        String[] antworten = new String[anzahl];

        for (int i = 0; i < antworten.length;i++ ) {
            antworten[i] = JOptionPane.showInputDialog("Bitte gib Antwort Nr." + i + " ein.");
        }

        return antworten;
    }

    public static int zufallsZahl(int minimal, int maximal){
        float zufall = (float)Math.random() * (maximal + minimal) + minimal;
        return Math.round(zufall);
    }


}
