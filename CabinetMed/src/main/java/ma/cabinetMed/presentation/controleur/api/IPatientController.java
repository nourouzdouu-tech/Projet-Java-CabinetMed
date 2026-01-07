package ma.cabinetMed.presentation.controleur.api;

import ma.cabinetMed.presentation.controleur.IEntityController;
import ma.cabinetMed.model.Patient;

public interface IPatientController extends IEntityController<Patient,Long> {

    void showDossierPatient(Long idPatient);
}
