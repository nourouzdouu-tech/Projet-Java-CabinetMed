package ma.cabinetMed.service.api.specificAPI;

import ma.cabinetMed.model.DossierMedical;
import ma.cabinetMed.model.Patient;
import ma.cabinetMed.repository.api.Exceptions.PatientException;

import java.util.List;

public interface IPatientService {
    DossierMedical findDossierByPatientId(Long idPatient) throws PatientException;
    List<Patient> getAll() throws PatientException;
}
