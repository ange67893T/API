package service;

import dao.CompteDAO;
import java.util.List;
import model.Compte;

public class CompteService {

    private CompteDAO compteDAO = new CompteDAO();

    // créer un compte
    public void creerCompte(Compte compte) {
        compteDAO.ajouterCompte(compte);
    }

    // lister tous les comptes
    public List<Compte> listerComptes() {
        return compteDAO.getComptes();
    }

    // dépôt
    public void depot(int id, double montant) {
        Compte compte = trouverCompte(id);
        if (compte != null) {
            compte.setSolde(compte.getSolde() + montant);
        }
    }

    // retrait
    public void retrait(int id, double montant) {
        Compte compte = trouverCompte(id);
        if (compte != null && compte.getSolde() >= montant) {
            compte.setSolde(compte.getSolde() - montant);
        }
    }

    // chercher un compte
    public Compte trouverCompte(int id) {
        for (Compte c : compteDAO.getComptes()) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
}