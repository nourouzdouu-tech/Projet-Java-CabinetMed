package ma.cabinetMed.repository.implementation;

import ma.cabinetMed.model.Médicament;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.IMedicamentRepository;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class MedicamentRepositoryRepo implements IMedicamentRepository {
        private static final File fileDBPath = new File("myFileBase/medicaments.txt");

        private String mapToLine(Médicament medicament) {
            return medicament.getId() + "," +
                    medicament.getNom() + "," +
                    medicament.getDescription() ;
        }

        private Médicament mapToMedicament(String line) throws DaoException {
            try {
                StringTokenizer st = new StringTokenizer(line, ",");
                Long id = Long.parseLong(st.nextToken());
                String nom = st.nextToken();
                String  description = st.nextToken();

                return new Médicament(id, nom, description);
            } catch (Exception e) {
                throw new DaoException("Erreur lors du mapping du médicament : " + e.getMessage());
            }
        }

        @Override
        public Médicament findByNom(String nom) throws DaoException {
            return findAll()
                    .stream()
                    .filter(med -> med.getNom().equalsIgnoreCase(nom))
                    .findFirst()
                    .orElseThrow(() -> new DaoException("Aucun médicament trouvé avec le nom " + nom));
        }

        @Override
        public List<Médicament> findByType(String type) throws DaoException {
            List<Médicament> results = new ArrayList<>();
            for (Médicament med : findAll()) {
                if (med.getDescription().equalsIgnoreCase(type)) {
                    results.add(med);
                }
            }
            return results;
        }

        @Override
        public List<Médicament> findAll() throws DaoException {
            List<Médicament> medicaments = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader(fileDBPath))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    medicaments.add(mapToMedicament(line));
                }
            } catch (IOException e) {
                throw new DaoException("Erreur lors de la lecture des médicaments : " + e.getMessage());
            }
            return medicaments;
        }

        @Override
        public Médicament findById(Long id) throws DaoException {
            return findAll()
                    .stream()
                    .filter(med -> med.getId().equals(id))
                    .findFirst()
                    .orElseThrow(() -> new DaoException("Aucun médicament trouvé avec l'id " + id));
        }

        @Override
        public Médicament save(Médicament newElement) throws DaoException {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath, true))) {
                writer.write(mapToLine(newElement));
                writer.newLine();
                return newElement;
            } catch (IOException e) {
                throw new DaoException("Erreur lors de l'enregistrement du médicament : " + e.getMessage());
            }
        }

        @Override
        public void update(Médicament newValuesElement) throws DaoException {
            List<Médicament> all = findAll();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath))) {
                for (Médicament med : all) {
                    if (med.getId().equals(newValuesElement.getId())) {
                        writer.write(mapToLine(newValuesElement));
                    } else {
                        writer.write(mapToLine(med));
                    }
                    writer.newLine();
                }
            } catch (IOException e) {
                throw new DaoException("Erreur lors de la mise à jour du médicament : " + e.getMessage());
            }
        }

        @Override
        public void deleteBy(Long id) throws DaoException {
            List<Médicament> all = findAll();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileDBPath))) {
                for (Médicament med : all) {
                    if (!med.getId().equals(id)) {
                        writer.write(mapToLine(med));
                        writer.newLine();
                    }
                }
            } catch (IOException e) {
                throw new DaoException("Erreur lors de la suppression du médicament : " + e.getMessage());
            }
        }

        @Override
        public void delete(Médicament element) throws DaoException {
            deleteBy(element.getId());
        }
    }
