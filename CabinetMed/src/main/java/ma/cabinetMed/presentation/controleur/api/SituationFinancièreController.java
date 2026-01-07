package ma.cabinetMed.presentation.controleur.api;

import ma.cabinetMed.model.Facture;
import ma.cabinetMed.model.SituationFinancière;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import java.util.List;

public interface SituationFinancièreController {


    SituationFinancière findByDossierMedicalId(Long dossierMedicalId) throws DaoException;
    void addFacture(Long idSituationFinanciere, Facture facture) throws DaoException;
    void updateMontantGlobalPaye(Long idSituationFinanciere, Double montantGlobalPaye) throws DaoException;
    void updateMontantGlobalRestant(Long idSituationFinanciere, Double montantGlobalRestant) throws DaoException;
    List<Facture> findAllFactures(Long idSituationFinanciere) throws DaoException;
    void deleteFacture(Long idSituationFinanciere, Long factureId) throws DaoException;
}
