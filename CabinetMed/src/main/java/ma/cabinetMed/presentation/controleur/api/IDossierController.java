package ma.cabinetMed.presentation.controleur.api;

import ma.cabinetMed.presentation.controleur.IEntityController;
import ma.cabinetMed.model.DossierMedical;

public interface IDossierController extends IEntityController<DossierMedical,Long> {


    void showPatientInfo(Long idDossier);
}
