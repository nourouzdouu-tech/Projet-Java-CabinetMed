package ma.cabinetMed.service.api.specificAPI;
import ma.cabinetMed.model.DossierMedical;
import ma.cabinetMed.model.enums.StatutPaiement;
import ma.cabinetMed.model.SituationFinancière;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import java.util.List;

public interface IDossierMedService {

    DossierMedical findByPatientId(Long idPatient) throws DaoException;


    void updateSituationFinancière(String numeroDossier, SituationFinancière situationFinanciere) throws DaoException;

    void updateStatutPaiement(String numeroDossier, StatutPaiement statutPaiement) throws DaoException;

    DossierMedical findById(String numeroDossier) throws DaoException;

    void deleteBy(String numeroDossier) throws DaoException;
}
