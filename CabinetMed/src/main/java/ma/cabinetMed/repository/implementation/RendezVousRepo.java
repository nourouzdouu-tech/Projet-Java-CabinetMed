package ma.cabinetMed.repository.implementation;

import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.model.*;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.IRendezVousRepository;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class RendezVousRepo implements IRendezVousRepository {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private List<RendezVous> rendezVousList = new ArrayList<>();

    @Override
    public RendezVous findById(Long id) throws DaoException {
        for (RendezVous rdv : rendezVousList) {
            if (rdv.getId().equals(id)) {
                return rdv;
            }
        }
        throw new DaoException("Rendez-vous non trouvé pour l'ID : " + id);
    }

    @Override
    public RendezVous save(RendezVous newElement) throws DaoException {
        return null;
    }

    @Override
    public List<RendezVous> findAll() {
        return new ArrayList<>(rendezVousList);
    }


    @Override
    public void update(RendezVous entity) throws DaoException {
        for (int i = 0; i < rendezVousList.size(); i++) {
            if (rendezVousList.get(i).getId().equals(entity.getId())) {
                rendezVousList.set(i, entity);
                return;
            }
        }
        throw new DaoException("Impossible de mettre à jour : Rendez-vous non trouvé pour l'ID : " + entity.getId());
    }

    @Override
    public void deleteBy(Long identity) throws ma.cabinetMed.repository.api.Exceptions.DaoException {

    }

    @Override
    public void delete(RendezVous element) throws ma.cabinetMed.repository.api.Exceptions.DaoException {

    }



    @Override
    public List<RendezVous> findByPatientId(Long patientId) throws DaoException {
        List<RendezVous> results = new ArrayList<>();
        for (RendezVous rdv : rendezVousList) {
            if (rdv.getPatient().getId().equals(patientId)) {
                results.add(rdv);
            }
        }
        return results;
    }

    @Override
    public List<RendezVous> findByDate(String date) throws DaoException {
        LocalDate targetDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        List<RendezVous> results = new ArrayList<>();
        for (RendezVous rdv : rendezVousList) {
            if (rdv.getDateHeure().toLocalDate().equals(targetDate)) {
                results.add(rdv);
            }
        }
        return results;
    }

    public void loadFromFile(String filePath) throws DaoException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                StringTokenizer st = new StringTokenizer(line, ",");
                Long id = Long.parseLong(st.nextToken());
                String dateStr = st.nextToken();
                Long dentisteId = Long.parseLong(st.nextToken());
                Long patientId = Long.parseLong(st.nextToken());
                String motif = st.nextToken();

                LocalDateTime date = LocalDateTime.parse(dateStr, formatter);

                // Simuler des méthodes pour récupérer Patient et Dentiste
                Patient patient = new Patient(patientId, "NomPatient", "PrenomPatient", "email@example.com", "CIN1234", null);
                Dentiste dentiste = new Dentiste(dentisteId, "NomDentiste", "PrenomDentiste", "userDentiste", "passwordDentiste", "Specialité", 5000.0, null, null);

                RendezVous rdv = new RendezVous(id, date, patient, dentiste, motif);
                rendezVousList.add(rdv);
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la lecture du fichier : " + e.getMessage());
        } catch (Exception e) {
            throw new DaoException("Erreur lors du mapping des données : " + e.getMessage());
        }
    }
}
