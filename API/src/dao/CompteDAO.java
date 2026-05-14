package dao;

import model.Compte;
import java.util.ArrayList;
import java.util.List;

public class CompteDAO {

    private List<Compte> comptes = new ArrayList<>();

    // ajouter un compte
    public void ajouterCompte(Compte compte) {
        comptes.add(compte);
    }

    // récupérer tous les comptes
    public List<Compte> getComptes() {
        return comptes;
    }
}