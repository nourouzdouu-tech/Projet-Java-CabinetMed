package ma.cabinetMed.model.enums;

public enum CategorieHistoriqueMedicale {
    CONTRE_INDICATION,
    MALADIE_CHRONIQUE,
    MALADIE_HEREDITAIRE,
    ALLERGIE,
    AUTRE;
    private String description;
    private Risque risqueAssocie;
}
