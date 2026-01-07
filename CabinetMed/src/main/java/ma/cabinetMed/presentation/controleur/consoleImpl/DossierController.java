package ma.cabinetMed.presentation.controleur.consoleImpl;

import ma.cabinetMed.presentation.controleur.api.IDossierController;
import ma.cabinetMed.repository.api.specificAPI.IDossierMedRepo;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

public class DossierController
                    implements IDossierController
{
    IDossierMedRepo dossierPatientRepo;

    @Override
    public void showPatientInfo(Long idDossier) {

        try {
                var dossier = dossierPatientRepo.findById(idDossier);
                    System.out.println(dossier.getPatient());
        } catch (DaoException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void showMainView() {
        try {
            dossierPatientRepo.findAll().forEach(System.out::println);
        } catch (DaoException e) {
            System.err.println(e.getMessage());
        }
    }


    public void setDossierPatientRepo(IDossierMedRepo dossierPatientRepo) {
        this.dossierPatientRepo = dossierPatientRepo;
    }
}
