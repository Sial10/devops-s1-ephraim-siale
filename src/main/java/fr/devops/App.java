package fr.devops;

public class App {

    public static String obtenirMessage() {
        return "Bonjour Jenkins ! Mon premier build Maven fonctionne.";
    }

    public static void main(String[] args) {
        System.out.println(obtenirMessage());
    }
}
