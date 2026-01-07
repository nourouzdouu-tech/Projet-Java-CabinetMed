package ma.cabinetMed.repository.implementation;


import ma.cabinetMed.model.*;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.IPrescriptionMedicaleRepository;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class PrescriptionMedicaleRepositoryRepo implements IPrescriptionMedicaleRepository {
    private static final File fileDBPath = new File("myFileBase/prescriptions.txt");

    private String mapToLine(PrescriptionMédicale prescription) {
        return prescription.getId() + "," +
                prescription.getMédicament().getId() + "," +
                prescription.getOrdonnance() + "," +
                prescription.getActe() + "," +
                prescription.getPosologie();
    }

    private PrescriptionMédicale mapToPrescription(String line) throws DaoException {
        try {
            StringTokenizer st = new StringTokenizer(line, ",");
            Long id = Long.parseLong(st.nextToken());
            Long medicamentId = Long.parseLong(st.nextToken());
            Long ordonnanceId = Long.parseLong(st.nextToken());
            Long acteId = Long.parseLong(st.nextToken());
            String posologie = st.nextToken();

            Médicament medicament = findMedicamentById(medicamentId);
            Ordonnance ordonnance = findOrdonnanceById(ordonnanceId);
            Acte acte = findActeById(acteId);

            return new PrescriptionMédicale(id, medicament, ordonnance, posologie,acte);
        } catch (Exception e) {
            throw new DaoException("Erreur lors du mapping de la prescription médicale : " + e.getMessage());
        }
    }

    public Médicament findMedicamentById(Long medicamentId) throws DaoException {
        return new Médicament();
    }

    public Ordonnance findOrdonnanceById(Long ordonnanceId) throws DaoException {
       return new Ordonnance();
    }

    public Acte findActeById(Long acteId) throws DaoException {
        return new Acte();
    }

    @Override
    public List<PrescriptionMédicale> findByMedicamentId(Long medicamentId) throws DaoException {
        List<PrescriptionMédicale> results = new ArrayList<>();
        for (PrescriptionMédicale p : findAll()) {
            if (p.getMédicament().getId().equals(medicamentId)) {
                results.add(p);
            }
        }
        return results;
    }

    @Override
    public List<PrescriptionMédicale> findByOrdonnanceId(Long ordonnanceId) throws DaoException {
        List<PrescriptionMédicale> results = new ArrayList<>();
        for (PrescriptionMédicale p : findAll()) {
            if (p.getOrdonnance().getId().equals(ordonnanceId)) {
                results.add(p);
            }
        }
        return results;
    }

    @Override
    public List<PrescriptionMédicale> findAll() throws DaoException {
        List<PrescriptionMédicale> prescriptions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileDBPath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                prescriptions.add(mapToPrescription(line));
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la lecture des prescriptions médicales : " + e.getMessage());
        }
        return prescriptions;
    }

    @Override
    public PrescriptionMédicale findById(Long id) throws DaoException {
        return findAll()
                .stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new DaoException("Aucune prescription trouvée avec l'id " + id));
    }

    @Override
    public PrescriptionMédicale save(PrescriptionMédicale newElement) throws DaoException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath, true))) {
            writer.write(mapToLine(newElement));
            writer.newLine();
            return newElement;
        } catch (IOException e) {
            throw new DaoException("Erreur lors de l'enregistrement de la prescription médicale : " + e.getMessage());
        }
    }

    @Override
    public void update(PrescriptionMédicale newValuesElement) throws DaoException {
        List<PrescriptionMédicale> all = findAll();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath))) {
            for (PrescriptionMédicale p : all) {
                if (p.getId().equals(newValuesElement.getId())) {
                    writer.write(mapToLine(newValuesElement));
                } else {
                    writer.write(mapToLine(p));
                }
                writer.newLine();
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la mise à jour de la prescription médicale : " + e.getMessage());
        }
    }

    @Override
    public void deleteBy(Long id) throws DaoException {
        List<PrescriptionMédicale> all = findAll();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath))) {
            for (PrescriptionMédicale p : all) {
                if (!p.getId().equals(id)) {
                    writer.write(mapToLine(p));
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la suppression de la prescription médicale : " + e.getMessage());
        }
    }

    @Override
    public void delete(PrescriptionMédicale element) throws DaoException {
        deleteBy(element.getId());
    }
}
