package ma.cabinetMed.repository.implementation;

import ma.cabinetMed.model.Ordonnance;
import ma.cabinetMed.model.Patient;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.IOrdonnanceRepository;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class OrdonnanceRepositoryRepo implements IOrdonnanceRepository {
    private static final File fileDBPath = new File("myFileBase/ordonnances.txt");

    private String mapToLine(Ordonnance ordonnance) {
        return ordonnance.getId() + "," +
                ordonnance.getDateEmission() + "," +
                ordonnance.getPatient().getId();
    }

    private Ordonnance mapToOrdonnance(String line) throws DaoException {
        try {
            StringTokenizer st = new StringTokenizer(line, ",");
            Long id = Long.parseLong(st.nextToken());
            String date = st.nextToken();
            Long patientId = Long.parseLong(st.nextToken());

            Patient patient = findPatientById(patientId);

            return new Ordonnance(id, date, patient);
        } catch (Exception e) {
            throw new DaoException("Erreur lors du mapping de l'ordonnance : " + e.getMessage());
        }
    }

    private Patient findPatientById(Long patientId) throws DaoException {
        // Exemple avec des données simulées
        return new Patient(patientId, "NomPatient", "PrenomPatient", "email@example.com", "CIN1234", null);
    }

    @Override
    public List<Ordonnance> findByDateEmission(String date) throws DaoException {
        return List.of();
    }

    @Override
    public List<Ordonnance> findByPatientId(Long patientId) throws DaoException {
        List<Ordonnance> results = new ArrayList<>();
        for (Ordonnance ord : findAll()) {
            if (ord.getPatient().getId().equals(patientId)) {
                results.add(ord);
            }
        }
        return results;
    }

    @Override
    public List<Ordonnance> findByDate(String date) throws DaoException {
        List<Ordonnance> results = new ArrayList<>();
        for (Ordonnance ord : findAll()) {
            if (ord.getDateEmission().equals(date)) {
                results.add(ord);
            }
        }
        return results;
    }

    @Override
    public List<Ordonnance> findAll() throws DaoException {
        List<Ordonnance> ordonnances = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileDBPath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                ordonnances.add(mapToOrdonnance(line));
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la lecture des ordonnances : " + e.getMessage());
        }
        return ordonnances;
    }

    @Override
    public Ordonnance findById(Long id) throws DaoException {
        return findAll()
                .stream()
                .filter(ord -> ord.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new DaoException("Aucune ordonnance trouvée avec l'id " + id));
    }

    @Override
    public Ordonnance save(Ordonnance newElement) throws DaoException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath, true))) {
            writer.write(mapToLine(newElement));
            writer.newLine();
            return newElement;
        } catch (IOException e) {
            throw new DaoException("Erreur lors de l'enregistrement de l'ordonnance : " + e.getMessage());
        }
    }

    @Override
    public void update(Ordonnance newValuesElement) throws DaoException {
        List<Ordonnance> all = findAll();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath))) {
            for (Ordonnance ord : all) {
                if (ord.getId().equals(newValuesElement.getId())) {
                    writer.write(mapToLine(newValuesElement));
                } else {
                    writer.write(mapToLine(ord));
                }
                writer.newLine();
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la mise à jour de l'ordonnance : " + e.getMessage());
        }
    }

    @Override
    public void deleteBy(Long id) throws DaoException {
        List<Ordonnance> all = findAll();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath))) {
            for (Ordonnance ord : all) {
                if (!ord.getId().equals(id)) {
                    writer.write(mapToLine(ord));
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la suppression de l'ordonnance : " + e.getMessage());
        }
    }

    @Override
    public void delete(Ordonnance element) throws DaoException {
        deleteBy(element.getId());
    }
}

