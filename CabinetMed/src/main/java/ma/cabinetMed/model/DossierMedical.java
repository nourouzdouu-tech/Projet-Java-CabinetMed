package ma.cabinetMed.model;

public class DossierMedical {
    private Long id;
    private String docteurTraitant;
    private Patient patient;

    public DossierMedical(Long id, String docteurTraitant) {
        this.id = id;
        this.docteurTraitant = docteurTraitant;
    }

    @Override
    public String toString() {
        return "DossierPatient{" +
                "id=" + id +
                ", docteurTraitant='" + docteurTraitant + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDocteurTraitant() {
        return docteurTraitant;
    }

    public void setDocteurTraitant(String docteurTraitant) {
        this.docteurTraitant = docteurTraitant;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
}
