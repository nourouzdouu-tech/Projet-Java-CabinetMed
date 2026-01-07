package ma.cabinetMed.presentation.controleur.consoleImpl;

import ma.cabinetMed.model.Facture;
import ma.cabinetMed.model.SituationFinancière;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.presentation.controleur.api.SituationFinancièreController;
import ma.cabinetMed.service.api.specificAPI.SituationFinancièreService;

import java.util.List;

public class SituationFinancièreControllerImpl implements SituationFinancièreController {

    private final SituationFinancièreService situationFinancièreService;

    // Constructeur avec injection de dépendance
    public SituationFinancièreControllerImpl(SituationFinancièreService situationFinancièreService) {
        this.situationFinancièreService = situationFinancièreService;
    }

    @Override
    public SituationFinancière findByDossierMedicalId(Long dossierMedicalId) throws DaoException {
        try {
            return situationFinancièreService.findByDossierMedicalId(dossierMedicalId);
        } catch (DaoException e) {
            throw new DaoException("Erreur dans le contrôleur lors de la récupération de la situation financière", e);
        }
    }

    @Override
    public void addFacture(Long idSituationFinanciere, Facture facture) throws DaoException {
        try {
            situationFinancièreService.addFacture(idSituationFinanciere, facture);
        } catch (DaoException e) {
            throw new DaoException("Erreur dans le contrôleur lors de l'ajout de la facture", e);
        }
    }

    @Override
    public void updateMontantGlobalPaye(Long idSituationFinanciere, Double montantGlobalPaye) throws DaoException {
        try {
            situationFinancièreService.updateMontantGlobalPaye(idSituationFinanciere, montantGlobalPaye);
        } catch (DaoException e) {
            throw new DaoException("Erreur dans le contrôleur lors de la mise à jour du montant global payé", e);
        }
    }

    @Override
    public void updateMontantGlobalRestant(Long idSituationFinanciere, Double montantGlobalRestant) throws DaoException {
        try {
            situationFinancièreService.updateMontantGlobalRestant(idSituationFinanciere, montantGlobalRestant);
        } catch (DaoException e) {
            throw new DaoException("Erreur dans le contrôleur lors de la mise à jour du montant global restant", e);
        }
    }

    @Override
    public List<Facture> findAllFactures(Long idSituationFinanciere) throws DaoException {
        try {
            return situationFinancièreService.findAllFactures(idSituationFinanciere);
        } catch (DaoException e) {
            throw new DaoException("Erreur dans le contrôleur lors de la récupération des factures", e);
        }
    }

    @Override
    public void deleteFacture(Long idSituationFinanciere, Long factureId) throws DaoException {
        try {
            situationFinancièreService.deleteFacture(idSituationFinanciere, factureId);
        } catch (DaoException e) {
            throw new DaoException("Erreur dans le contrôleur lors de la suppression de la facture", e);
        }
    }
}

