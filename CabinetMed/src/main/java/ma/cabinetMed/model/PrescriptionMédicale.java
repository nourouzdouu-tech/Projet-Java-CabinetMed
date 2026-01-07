package ma.cabinetMed.model;

public class PrescriptionMédicale {

        private Long id;
        private Médicament médicament;
        private Ordonnance ordonnance;
        private String posologie;
        private Acte acte;

        public PrescriptionMédicale(){}

        public PrescriptionMédicale(Long id, Médicament médicament,Ordonnance ordonnance, String posologie,Acte acte) {
            this.id = id;
            this.médicament = médicament;
            this.posologie = posologie;
            this.acte=acte;
            this.ordonnance=ordonnance;
        }

        public Long getId() {
            return id;
        }

    public Ordonnance getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(Ordonnance ordonnance) {
        this.ordonnance = ordonnance;
    }

    public void setId(Long id) {
            this.id = id;
        }

        public Médicament getMédicament() {
            return médicament;
        }

        public void setMédicament(Médicament médicament) {
            this.médicament = médicament;
        }

        public String getPosologie() {
            return posologie;
        }

        public void setPosologie(String posologie) {
            this.posologie = posologie;
        }

    public Acte getActe() {
        return acte;
    }

    public void setActe(Acte acte) {
        this.acte = acte;
    }
}


