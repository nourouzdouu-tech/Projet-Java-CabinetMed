package ma.cabinetMed.presentation.controleur.consoleImpl;

import ma.cabinetMed.presentation.controleur.api.IPatientController;
import ma.cabinetMed.repository.api.Exceptions.PatientException;
import ma.cabinetMed.service.api.specificAPI.IPatientService;

public class PatientController
                 implements IPatientController
{
    IPatientService service;

    public void setService(IPatientService service) {
        this.service = service;
    }

    @Override
    public void showDossierPatient(Long idPatient) {

        try {
           var dossier = service.findDossierByPatientId(idPatient);
            System.out.println(dossier);
        } catch (PatientException e) {
            System.err.println(e.getMessage());
        }

    }
    @Override
    public void showMainView() {

        try {
            service.getAll().forEach(System.out::println);

        } catch (PatientException e) {
            System.err.println(e.getMessage());
        }
    }
}
