package ma.cabinetMed.model;

import java.time.LocalDateTime;

public class RendezVous {

        private Long id;
        private LocalDateTime dateHeure;
        private Patient patient;
        private Dentiste dentiste;
        private String motif;

        public RendezVous(){};

        public RendezVous(Long id, LocalDateTime dateHeure, Patient patient, Dentiste dentiste, String motif) {
            this.id = id;
            this.dateHeure = dateHeure;
            this.patient = patient;
            this.dentiste = dentiste;
            this.motif = motif;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public LocalDateTime getDateHeure() {
            return dateHeure;
        }

        public void setDateHeure(LocalDateTime dateHeure) {
            this.dateHeure = dateHeure;
        }

        public Patient getPatient() {
            return patient;
        }

        public void setPatient(Patient patient) {
            this.patient = patient;
        }

        public Dentiste getDentiste() {
            return dentiste;
        }

        public void setDentiste(Dentiste dentiste) {
            this.dentiste = dentiste;
        }

        public String getMotif() {
            return motif;
        }

        public void setMotif(String motif) {
            this.motif = motif;
        }
    }

