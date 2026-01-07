package ma.cabinetMed.model;

public class InterventionMédecin {

    private Long idIntervention;
    private String noteMedecin;
    private Acte acte;
    private Consultation consultation;
    private Long dent;
    private Double prixPatient;

    // Constructeur par défaut
    public InterventionMédecin() {
    }

    // Constructeur avec paramètres
    public InterventionMédecin(Long idIntervention, String noteMedecin, Acte acte, Consultation consultation, Long dent, Double prixPatient) {
        this.idIntervention = idIntervention;
        this.noteMedecin = noteMedecin;
        this.acte = acte;
        this.consultation = consultation;
        this.dent = dent;
        this.prixPatient = prixPatient;
    }

    // Getter et Setter pour idIntervention
    public Long getIdIntervention() {
        return idIntervention;
    }

    public void setIdIntervention(Long idIntervention) {
        this.idIntervention = idIntervention;
    }

    // Getter et Setter pour noteMedecin
    public String getNoteMedecin() {
        return noteMedecin;
    }

    public void setNoteMedecin(String noteMedecin) {
        this.noteMedecin = noteMedecin;
    }

    public Acte getActe() {
        return acte;
    }

    public void setActe(Acte acte) {
        this.acte = acte;
    }

    // Getter et Setter pour consultation
    public Consultation getConsultation() {
        return consultation;
    }

    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }

    // Getter et Setter pour dent
    public Long getDent() {
        return dent;
    }

    public void setDent(Long dent) {
        this.dent = dent;
    }

    // Getter et Setter pour prixPatient
    public Double getPrixPatient() {
        return prixPatient;
    }

    public void setPrixPatient(Double prixPatient) {
        this.prixPatient = prixPatient;
    }

    @Override
    public String toString() {
        return "InterventionMedicale{" +
                "idIntervention=" + idIntervention +
                ", noteMedecin='" + noteMedecin + '\'' +
                ", acte='" + acte + '\'' +
                ", consultation=" + consultation +
                ", dent=" + dent +
                ", prixPatient=" + prixPatient +
                '}';
    }
}
