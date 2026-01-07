
package ma.cabinetMed.repository.implementation;

import ma.cabinetMed.model.SituationFinancière;
import ma.cabinetMed.model.enums.StatutPaiement;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.ConsultationRepo;
import ma.cabinetMed.repository.api.specificAPI.IDossierMedRepo;
import ma.cabinetMed.repository.api.specificAPI.IPatientRepository;
import ma.cabinetMed.model.DossierMedical;
import ma.cabinetMed.model.Patient;
import ma.cabinetMed.repository.api.specificAPI.SituationFinancièreRepo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class DossierMedicalRepo implements IDossierMedRepo {
    private IPatientRepository patientRepository;
    private static final
    File fileDBPath = new File("myFileBase/dossiers.txt");

    public IPatientRepository getPatientRepository() {
        return patientRepository;
    }

    public void setPatientRepository(IPatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    private String mapToLine(DossierMedical dossier){
        String Str = null;
        var id = dossier.getId();
        var nomDocteur = dossier.getDocteurTraitant();
        var idPatient = dossier.getPatient().getId();

        Str = id + "-"
                + (nomDocteur == null ? "null" : nomDocteur) + "-"
                + (dossier.getPatient().getId() == null ? "null" : idPatient);

        return Str;
    }
    private DossierMedical mapToDossier(String fileLine) throws DaoException {
        DossierMedical dossier = null;
        try {
            StringTokenizer st = new StringTokenizer(fileLine, "-");
            String value = st.nextToken();
            Long id = Long.parseLong(value);
            value = st.nextToken();
            String nomDocteur = (value.equals("null") ? null : value);
            value = st.nextToken();
            Patient patient = (value.equals("null") ? null :
                    patientRepository.findById(Long.parseLong(value)));

            dossier = new DossierMedical(id, nomDocteur);
            dossier.setPatient(patient);
            patient.setDossierPatient(dossier);

            return dossier;
        } catch (NumberFormatException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public DossierMedical findByPatientId(Long idPatient) throws DaoException {
        List<DossierMedical> allDossiers = findAll();
        System.out.println("Dossiers chargés: " + allDossiers.size());  // Log du nombre de dossiers

        DossierMedical dossier = allDossiers.stream()
                .filter(d -> d.getPatient() != null && d.getPatient().getId().equals(idPatient))
                .findFirst()
                .orElseThrow(() -> new DaoException("Aucun dossier n'est lié au patient n° " + idPatient));

        System.out.println("Dossier trouvé: " + dossier.getId());  // Log du dossier trouvé
        return dossier;

    }

    @Override
    public void setConsultationRepo(ConsultationRepo consultationRepo) {

    }

    @Override
    public void setOrdonnanceRepo(OrdonnanceRepositoryRepo ordonnanceRepo) {

    }

    @Override
    public void setRendezVousRepo(RendezVousRepo rendezVousRepo) {

    }

    @Override
    public void setSituationFinancièreRepo(SituationFinancièreRepo situationFinancièreRepo) {

    }

    @Override
    public void updateSituationFinancière(String numeroDossier, SituationFinancière situationFinanciere) throws DaoException {

    }

    @Override
    public void updateStatutPaiement(String numeroDossier, StatutPaiement statutPaiement) throws DaoException {

    }

    @Override
    public List<DossierMedical> findAll() throws DaoException {
        List<DossierMedical> dossiers = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileDBPath))) {
            reader.lines().skip(1).forEach(line -> {
                try {
                    DossierMedical dossier = mapToDossier(line);
                    dossiers.add(dossier);
                } catch (DaoException e) {
                    System.err.println("Erreur lors du mapping du dossier : " + e.getMessage());
                }
            });
            return dossiers;
        } catch (IOException e) {
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public DossierMedical findById(Long identity) throws DaoException {
        return findAll()
                .stream()
                .filter(d -> d.getId().equals(identity))
                .findFirst()
                .orElseThrow(()->new DaoException("Aucun dossier trouvé ayant le n° "+identity));
    }

    @Override
    public DossierMedical save(DossierMedical newElement) throws DaoException {
        return null;
    }

    @Override
    public void update(DossierMedical newValuesElement) throws DaoException {

    }

    @Override
    public void deleteBy(Long identity) throws DaoException {

    }

    @Override
    public void delete(DossierMedical element) throws DaoException {

    }
}
