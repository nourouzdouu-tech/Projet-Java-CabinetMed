package ma.cabinetMed.model;

import java.util.List;

public class Cabinet {

        private Long id;
        private String nom;
        private String adresse;
    private List<Utilisateur> utilisateurs;;

    public Cabinet(){}

        public Cabinet(Long id, String nom, String adresse) {
            this.id = id;
            this.nom = nom;
            this.adresse = adresse;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getNom() {
            return nom;
        }

        public void setNom(String nom) {
            this.nom = nom;
        }

        public String getAdresse() {
            return adresse;
        }

        public void setAdresse(String adresse) {
            this.adresse = adresse;
        }

    public List<Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }

    public void setUtilisateurs(List<Utilisateur> utilisateurs) {
        this.utilisateurs = utilisateurs;
    }
}


