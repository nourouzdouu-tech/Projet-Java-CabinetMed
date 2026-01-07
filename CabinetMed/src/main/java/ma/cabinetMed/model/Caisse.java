package ma.cabinetMed.model;

import java.util.List;

public class Caisse {
    private Long idCaisse; // Identifiant unique de la caisse
    private Double recetteDuMois; // Recette totale du mois
    private Double recetteDeLAnnee; // Recette totale de l'année
    private Double recetteDuJour; // Recette totale du jour
    private List<SituationFinancière> situationFinanciere; // Liste des situations financières
    private Cabinet cabinet; // Cabinet associé à la caisse

    // Constructeur par défaut
    public Caisse() {
    }

    // Getters et setters
    public Long getIdCaisse() {
        return idCaisse;
    }

    public void setIdCaisse(Long idCaisse) {
        this.idCaisse = idCaisse;
    }

    public Double getRecetteDuMois() {
        return recetteDuMois;
    }

    public void setRecetteDuMois(Double recetteDuMois) {
        this.recetteDuMois = recetteDuMois;
    }

    public Double getRecetteDeLAnnee() {
        return recetteDeLAnnee;
    }

    public void setRecetteDeLAnnee(Double recetteDeLAnnee) {
        this.recetteDeLAnnee = recetteDeLAnnee;
    }

    public Double getRecetteDuJour() {
        return recetteDuJour;
    }

    public void setRecetteDuJour(Double recetteDuJour) {
        this.recetteDuJour = recetteDuJour;
    }

    public List<SituationFinancière> getSituationFinanciere() {
        return situationFinanciere;
    }

    public void setSituationFinanciere(List<SituationFinancière> situationFinanciere) {
        this.situationFinanciere = situationFinanciere;
    }

    public Cabinet getCabinet() {
        return cabinet;
    }

    public void setCabinet(Cabinet cabinet) {
        this.cabinet = cabinet;
    }


}
