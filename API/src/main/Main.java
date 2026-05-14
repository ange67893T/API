package main;

import model.Compte;
import service.CompteService;

public class Main {

    public static void main(String[] args) {

        CompteService service = new CompteService();

        // création des comptes
        Compte c1 = new Compte(1, "Brenda", 10000);
        Compte c2 = new Compte(2, "Jean", 5000);

        service.creerCompte(c1);
        service.creerCompte(c2);

        // opérations
        service.depot(1, 3000);
        service.retrait(2, 1000);

        // affichage
        System.out.println("=== LISTE DES COMPTES ===");
        for (Compte c : service.listerComptes()) {
            System.out.println(c);
        }
    }
}