package model;

public class Compte {
    private int id;
    private String nomClient;
    private double solde;

    public Compte(int id, String nomClient, double solde) {
        this.id = id;
        this.nomClient = nomClient;
        this.solde = solde;
    }

    public int getId() {
        return id;
    }

    public String getNomClient() {
        return nomClient;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    @Override
    public String toString() {
        return "Compte{id=" + id +
                ", nomClient='" + nomClient + '\'' +
                ", solde=" + solde +
                "}";
    }
}