package ma.cabinetMed.model;

import java.util.ArrayList;
import java.util.List;

public class Ordonnance {

        private Long id;
        private String dateEmission;
        private Patient patient;
        private List<PrescriptionMédicale> prescriptions;

        public  Ordonnance(){}
        public Ordonnance(Long id, String dateEmission,Patient patient) {
            this.id = id;
            this.dateEmission = dateEmission;
            this.patient=patient;
            this.prescriptions = new ArrayList<>();
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getDateEmission() {
            return dateEmission;
        }

        public void setDateEmission(String dateEmission) {
            this.dateEmission = dateEmission;
        }

        public List<PrescriptionMédicale> getPrescriptions() {
            return prescriptions;
        }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public void addPrescription(PrescriptionMédicale prescription) {
            this.prescriptions.add(prescription);
        }
    }


