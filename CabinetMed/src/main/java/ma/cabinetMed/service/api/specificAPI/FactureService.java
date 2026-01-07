package ma.cabinetMed.service.api.specificAPI;
import ma.cabinetMed.model.Facture;
import ma.cabinetMed.model.enums.TypePaiement;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import java.time.LocalDate;
import java.util.List;

public interface FactureService {

    Facture findByConsultationId(Long idConsultation) throws DaoException;

    List<Facture> findByDateFacturation(LocalDate dateFacturation) throws DaoException;

    void updateMontantPaye(Long idFacture, double montantPaye) throws DaoException;

    void updateTypePaiement(Long idFacture, TypePaiement typePaiement) throws DaoException;

    void deleteBySituationFinanciereId(Long idSituationFinanciere) throws DaoException;

    List<Facture> findAll();

    Facture findById(Long id);

    void save(Facture facture);

    void deleteById(Long id);
}
