package ma.cabinetMed.service.implementation;

import ma.cabinetMed.model.DossierMedical;
import ma.cabinetMed.model.Patient;
import ma.cabinetMed.repository.api.specificAPI.IDossierMedRepo;
import ma.cabinetMed.repository.api.specificAPI.IPatientRepository;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.Exceptions.PatientException;
import ma.cabinetMed.service.api.specificAPI.IPatientService;

import java.util.List;

public class PatientService implements IPatientService {
    private  IPatientRepository patientRepository;
    private IDossierMedRepo dossierPatientRepo;

    public PatientService(IPatientRepository patientRepository, IDossierMedRepo dossierPatientRepo) {
        this.patientRepository = patientRepository;
        this.dossierPatientRepo = dossierPatientRepo;
    }

    @Override
    public List<Patient> getAll() throws PatientException {
        try {

            return patientRepository.findAll();

        } catch (DaoException e) {
            throw new PatientException(e.getMessage());
        }
    }

    @Override
    public DossierMedical findDossierByPatientId(Long id) throws PatientException {

        try {
            Patient patient = null;
            patient = patientRepository.findById(id);
            DossierMedical dossier = dossierPatientRepo.findByPatientId(id);
            patient.setDossierPatient(dossier);
            dossier.setPatient(patient);
            return dossier;

        } catch (DaoException e) {
            throw new PatientException(e.getMessage());
        }

    }

    public IPatientRepository getPatientRepository() {
        return patientRepository;
    }

    public void setPatientRepository(IPatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public IDossierMedRepo getDossierPatientRepo() {
        return dossierPatientRepo;
    }

    public void setDossierPatientRepo(IDossierMedRepo dossierPatientRepo) {
        this.dossierPatientRepo = dossierPatientRepo;
    }
}
