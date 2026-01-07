package ma.cabinetMed.repository.implementation;

import ma.cabinetMed.model.Facture;
import ma.cabinetMed.model.SituationFinancière;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.SituationFinancièreRepo;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public   class SituationFinancièreImpl implements SituationFinancièreRepo {
    private static final File fileDBPath = new File("myFileBase/SituationsFinancieres.txt");

    private String mapToLine(SituationFinancière situation) {
        var id = situation.getIdSituationFinanciere();
        var patientId = situation.getPatient() == null ? "null" : situation.getPatient().getId().toString();
        var dateCreation = situation.getDateCreation() == null ? "null" : situation.getDateCreation().toString();
        var montantRestant = situation.getMontantGlobalRestant() == null ? "null" : situation.getMontantGlobalRestant().toString();
        var montantPaye = situation.getMontantGlobalPaye() == null ? "null" : situation.getMontantGlobalPaye().toString();
        return id + "-" + patientId + "-" + dateCreation + "-" + montantRestant + "-" + montantPaye;
    }

    private SituationFinancière mapToSituation(String line) throws DaoException {
        try {
            StringTokenizer st = new StringTokenizer(line, "-");
            Long id = Long.parseLong(st.nextToken());
            Long dossierMedicalId = st.nextToken().equals("null") ? null : Long.parseLong(st.nextToken());
            LocalDate dateCreation = st.nextToken().equals("null") ? null : LocalDate.parse(st.nextToken());
            Double montantRestant = st.nextToken().equals("null") ? null : Double.parseDouble(st.nextToken());
            Double montantPaye = st.nextToken().equals("null") ? null : Double.parseDouble(st.nextToken());

            SituationFinancière situation = new SituationFinancière();
            situation.setIdSituationFinanciere(id);
            situation.setDateCreation(dateCreation);
            situation.setMontantGlobalRestant(montantRestant);
            situation.setMontantGlobalPaye(montantPaye);
            // Le dossier médical doit être récupéré si nécessaire à partir d'un autre repo
            return situation;
        } catch (Exception e) {
            throw new DaoException("Erreur de mapping de la situation financière : " + e.getMessage());
        }
    }

    private List<SituationFinancière> loadAll() throws DaoException {
        List<SituationFinancière> situations = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileDBPath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                situations.add(mapToSituation(line));
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors du chargement des données : " + e.getMessage());
        }
        return situations;
    }

    private void saveAll(List<SituationFinancière> situations) throws DaoException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath))) {
            for (SituationFinancière situation : situations) {
                writer.write(mapToLine(situation));
                writer.newLine();
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la sauvegarde des données : " + e.getMessage());
        }
    }

    @Override
    public SituationFinancière findByDossierMedicalId(Long dossierMedicalId) throws DaoException {
        return loadAll().stream()
                .filter(situation -> situation.getPatient() != null &&
                        dossierMedicalId.equals(situation.getPatient().getId()))
                .findFirst()
                .orElseThrow(() -> new DaoException("Aucune situation financière trouvée pour le dossier médical ID : " + dossierMedicalId));
    }

    @Override
    public void addFacture(Long idSituationFinanciere, Facture facture) throws DaoException {
        List<SituationFinancière> situations = loadAll();
        SituationFinancière situation = situations.stream()
                .filter(s -> idSituationFinanciere.equals(s.getIdSituationFinanciere()))
                .findFirst()
                .orElseThrow(() -> new DaoException("Situation financière introuvable avec l'ID : " + idSituationFinanciere));
        situation.getFactures().add(facture);
        saveAll(situations);
    }

    @Override
    public void updateMontantGlobalPaye(Long idSituationFinanciere, Double montantGlobalPaye) throws DaoException {
        List<SituationFinancière> situations = loadAll();
        situations.stream()
                .filter(s -> idSituationFinanciere.equals(s.getIdSituationFinanciere()))
                .forEach(s -> s.setMontantGlobalPaye(montantGlobalPaye));
        saveAll(situations);
    }

    @Override
    public void updateMontantGlobalRestant(Long idSituationFinanciere, Double montantGlobalRestant) throws DaoException {
        List<SituationFinancière> situations = loadAll();
        situations.stream()
                .filter(s -> idSituationFinanciere.equals(s.getIdSituationFinanciere()))
                .forEach(s -> s.setMontantGlobalRestant(montantGlobalRestant));
        saveAll(situations);
    }

    @Override
    public List<Facture> findAllFactures(Long idSituationFinanciere) throws DaoException {
        return loadAll().stream()
                .filter(s -> idSituationFinanciere.equals(s.getIdSituationFinanciere()))
                .findFirst()
                .orElseThrow(() -> new DaoException("Situation financière introuvable avec l'ID : " + idSituationFinanciere))
                .getFactures();
    }

    @Override
    public void deleteFacture(Long idSituationFinanciere, Long factureId) throws DaoException {
        List<SituationFinancière> situations = loadAll();
        situations.stream()
                .filter(s -> idSituationFinanciere.equals(s.getIdSituationFinanciere()))
                .forEach(s -> s.getFactures().removeIf(f -> factureId.equals(f.getIdFacture())));
        saveAll(situations);
    }

    @Override
    public List<SituationFinancière> findAll() throws DaoException {
        return List.of();
    }

    @Override
    public SituationFinancière findById(Long identity) throws DaoException {
        return loadAll().stream()
                .filter(s -> identity.equals(s.getIdSituationFinanciere()))
                .findFirst()
                .orElseThrow(() -> new DaoException("Situation financière introuvable avec l'ID : " + identity));
    }

    @Override
    public SituationFinancière save(SituationFinancière newElement) throws DaoException {
        List<SituationFinancière> situations = loadAll();
        situations.add(newElement);
        saveAll(situations);
        return newElement;
    }

    @Override
    public void update(SituationFinancière newValuesElement) throws DaoException {
        List<SituationFinancière> situations = loadAll();
        for (int i = 0; i < situations.size(); i++) {
            if (situations.get(i).getIdSituationFinanciere().equals(newValuesElement.getIdSituationFinanciere())) {
                situations.set(i, newValuesElement);
                break;
            }
        }
        saveAll(situations);
    }

    @Override
    public void deleteBy(Long identity) throws DaoException {
        List<SituationFinancière> situations = loadAll();
        situations.removeIf(s -> identity.equals(s.getIdSituationFinanciere()));
        saveAll(situations);
    }

    @Override
    public void delete(SituationFinancière element) throws DaoException {
        deleteBy(element.getIdSituationFinanciere());
    }
}
