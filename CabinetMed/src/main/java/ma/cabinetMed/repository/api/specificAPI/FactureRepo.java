package ma.cabinetMed.repository.api.specificAPI;

import ma.cabinetMed.model.Facture;
import ma.cabinetMed.model.enums.TypePaiement;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.IDao;

import java.time.LocalDate;
import java.util.List;

public interface FactureRepo extends IDao<Facture, Long> {

    Facture findByConsultationId(Long idConsultation) throws DaoException;


    List<Facture> findByDateFacturation(LocalDate dateFacturation) throws DaoException;


    void updateMontantPaye(Long idFacture, double montantPaye) throws DaoException;

    void updateTypePaiement(Long idFacture, TypePaiement typePaiement) throws DaoException;


    void deleteBySituationFinanciereId(Long idSituationFinanciere) throws DaoException;
}
