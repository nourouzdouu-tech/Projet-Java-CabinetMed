package ma.cabinetMed.model;

import ma.cabinetMed.model.enums.CategorieActe;

import java.util.List;

public class Acte {
    private Long idActe;
    private String libelle;
    private Double prixDeBase;
    private CategorieActe categorie;
 //   private List<InterventionMédecin> interventions;

    public Acte() {}

    public Acte(Long idActe, String libelle, Double prixDeBase, CategorieActe categorie) {
        this.idActe = idActe;
        this.libelle = libelle;
        this.prixDeBase = prixDeBase;
        this.categorie = categorie;
    }

    public Long getIdActe() {
        return idActe;
    }

    public void setIdActe(Long idActe) {
        this.idActe = idActe;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Double getPrixDeBase() {
        return prixDeBase;
    }

    public void setPrixDeBase(Double prixDeBase) {
        this.prixDeBase = prixDeBase;
    }

    public CategorieActe getCategorie() {
        return categorie;
    }

    public void setCategorie(CategorieActe categorie) {
        this.categorie = categorie;
    }

  /*  public List<InterventionMédecin> getInterventions() {
        return interventions;
    }

    public void setInterventions(List<InterventionMédecin> interventions) {
        this.interventions = interventions;
    }
*/

}