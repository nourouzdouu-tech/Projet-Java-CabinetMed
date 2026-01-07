package ma.cabinetMed.repository.implementation;

import ma.cabinetMed.model.enums.Sexe;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.IPatientRepository;
import ma.cabinetMed.model.Patient;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class PatientRepo implements IPatientRepository
{
    private static final
    File fileDBPath = new File("myFileBase/Patients.txt");


    private String mapToLine(Patient patient){
        String patientStr = null;
        var id          = patient.getId();
        var nom         = patient.getNom();
        var prenom      = patient.getPrenom();
        var email       = patient.getEmail();
        var cin         = patient.getCin();
        var sexe        = patient.getSexe();

        patientStr = id + "-"
                + (nom==null ? "null" : nom) + "-"
                + (prenom==null ? "null" : prenom) + "-"
                + (email==null ? "null" : email) + "-"
                + (cin==null ? "null" : cin) + "-"
                + (sexe==null ? "null" : sexe.toString());

        return patientStr;
    }
    private Patient mapToPatient(String fileLine) throws DaoException{
        Patient patient = null;
        try{
            StringTokenizer st = new StringTokenizer(fileLine, "-");
            String  value    = st.nextToken();
            Long id          = Long.parseLong(value);
            value    = st.nextToken();
            String nom       = (value.equals("null") ? null : value);
            value    = st.nextToken();
            String prenom    = (value.equals("null") ? null : value);
            value    = st.nextToken();
            String email     = (value.equals("null") ? null : value);
            value    = st.nextToken();
            String cin       = (value.equals("null") ? null : value);
            Sexe genre      = (value.equals("null") ?
                    null :
                    (value.equals("Homme")
                            ? Sexe.HOMME
                            : Sexe.FEMME)
            );
            patient = new Patient(id,nom, prenom, email, cin, genre);

            return patient;
        }catch (NumberFormatException e){
            throw new DaoException(e.getMessage());
        }
    }

    @Override
    public List<Patient> findAll() throws DaoException {
        List<Patient> patients = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileDBPath));){
            reader
                    .lines()
                    .skip(1)
                    .forEach(line -> {
                        try {
                            Patient patient = mapToPatient(line);
                            patients.add(patient);
                        } catch (DaoException e) {
                            System.err.println("Erreur lors du mapping du patient : " + e.getMessage());
                        }
                    });
            return patients;
        }catch (IOException e){
            throw new DaoException(e.getMessage());
        }
    }
    @Override
    public Patient findByCIN(String cin) throws DaoException {
        return null;
    }

    @Override
    public List<Patient> findByCINLike(String motCle) throws DaoException {
        return List.of();
    }

    @Override
    public List<Patient> findBySexe(Sexe sexe) throws DaoException {
        return List.of();
    }

    @Override
    public Patient findById(Long identity) throws DaoException {
        return findAll()
                .stream()
                .filter(patient -> patient.getId().equals(identity))
                .findFirst()
                .orElseThrow(()-> new DaoException
                        ("le Patient avec l'id n° "+identity + " n'existe pas"));
    }

    @Override
    public Patient save(Patient newElement) throws DaoException {
        return null;
    }

    @Override
    public void update(Patient newValuesElement) throws DaoException {

    }

    @Override
    public void deleteBy(Long identity) throws DaoException {

    }

    @Override
    public void delete(Patient element) throws DaoException {

    }
}

