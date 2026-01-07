package ma.cabinetMed.repository.implementation;

import ma.cabinetMed.model.Cabinet;
import ma.cabinetMed.repository.api.specificAPI.ICabinetRepository;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class CabinetRepositoryRepo implements ICabinetRepository {
    private static final File fileDBPath = new File("myFileBase/cabinets.txt");

    private String mapToLine(Cabinet cabinet) {
        return cabinet.getId() + "," +
                cabinet.getNom() + "," +
                cabinet.getAdresse();
    }

    private Cabinet mapToCabinet(String line) throws DaoException {
        try {
            StringTokenizer st = new StringTokenizer(line, ",");
            Long id = Long.parseLong(st.nextToken());
            String nom = st.nextToken();
            String adresse = st.nextToken();

            return new Cabinet(id, nom, adresse);
        } catch (Exception e) {
            throw new DaoException("Erreur lors du mapping du cabinet : " + e.getMessage());
        }
    }

    @Override
    public Cabinet findByNom(String nom) throws DaoException {
        return findAll()
                .stream()
                .filter(c -> c.getNom().equalsIgnoreCase(nom))
                .findFirst()
                .orElseThrow(() -> new DaoException("Aucun cabinet trouvé avec le nom " + nom));
    }

    @Override
    public List<Cabinet> findAll() throws DaoException {
        List<Cabinet> cabinets = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileDBPath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                cabinets.add(mapToCabinet(line));
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la lecture des cabinets : " + e.getMessage());
        }
        return cabinets;
    }

    @Override
    public Cabinet findById(Long id) throws DaoException {
        return findAll()
                .stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new DaoException("Aucun cabinet trouvé avec l'id " + id));
    }

    @Override
    public Cabinet save(Cabinet newElement) throws DaoException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath, true))) {
            writer.write(mapToLine(newElement));
            writer.newLine();
            return newElement;
        } catch (IOException e) {
            throw new DaoException("Erreur lors de l'enregistrement du cabinet : " + e.getMessage());
        }
    }

    @Override
    public void update(Cabinet newValuesElement) throws DaoException {
        List<Cabinet> all = findAll();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath))) {
            for (Cabinet c : all) {
                if (c.getId().equals(newValuesElement.getId())) {
                    writer.write(mapToLine(newValuesElement));
                } else {
                    writer.write(mapToLine(c));
                }
                writer.newLine();
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la mise à jour du cabinet : " + e.getMessage());
        }
    }

    @Override
    public void deleteBy(Long id) throws DaoException {
        List<Cabinet> all = findAll();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath))) {
            for (Cabinet c : all) {
                if (!c.getId().equals(id)) {
                    writer.write(mapToLine(c));
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            throw new DaoException("Erreur lors de la suppression du cabinet : " + e.getMessage());
        }
    }

    @Override
    public void delete(Cabinet element) throws DaoException {
        deleteBy(element.getId());
    }
}
