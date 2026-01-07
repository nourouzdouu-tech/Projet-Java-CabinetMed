package ma.cabinetMed.presentation.controleur.consoleImpl;

import ma.cabinetMed.model.Facture;
import ma.cabinetMed.model.enums.TypePaiement;
import ma.cabinetMed.presentation.controleur.api.IFactureController;
import ma.cabinetMed.service.api.specificAPI.FactureService;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.time.LocalDate;
import java.util.List;

public class FactureControllerImpl implements IFactureController {

    private FactureService factureService;

    // Constructeur pour injecter le service
    public FactureControllerImpl(FactureService factureService) {
        this.factureService = factureService;
    }

    @Override
    public List<Facture> findAll() {
        try {
            return factureService.findAll();
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération de toutes les factures : " + e.getMessage());
            return null;
        }
    }

    @Override
    public Facture findById(Long id) {
        try {
            return factureService.findById(id);
        } catch (DaoException e) {
            System.err.println("Erreur lors de la récupération de la facture par ID : " + e.getMessage());
            return null;
        }
    }

    @Override
    public void save(Facture facture) {
        try {
            factureService.save(facture);
        } catch (Exception e) {
            System.err.println("Erreur lors de la sauvegarde de la facture : " + e.getMessage());
        }
    }

    @Override
    public void deleteById(Long id) {
        try {
            factureService.deleteById(id);
        } catch (Exception e) {
            System.err.println("Erreur lors de la suppression de la facture par ID : " + e.getMessage());
        }
    }

    @Override
    public Facture findByConsultationId(Long idConsultation) {
        try {
            return factureService.findByConsultationId(idConsultation);
        } catch (DaoException e) {
            System.err.println("Erreur lors de la récupération de la facture par ID de consultation : " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Facture> findByDateFacturation(LocalDate dateFacturation) {
        try {
            return factureService.findByDateFacturation(dateFacturation);
        } catch (DaoException e) {
            System.err.println("Erreur lors de la récupération des factures par date de facturation : " + e.getMessage());
            return null;
        }
    }

    @Override
    public void updateMontantPaye(Long idFacture, double montantPaye) {
        try {
            factureService.updateMontantPaye(idFacture, montantPaye);
        } catch (DaoException e) {
            System.err.println("Erreur lors de la mise à jour du montant payé de la facture : " + e.getMessage());
        }
    }

    @Override
    public void updateTypePaiement(Long idFacture, TypePaiement typePaiement) {
        try {
            factureService.updateTypePaiement(idFacture, typePaiement);
        } catch (DaoException e) {
            System.err.println("Erreur lors de la mise à jour du type de paiement de la facture : " + e.getMessage());
        }
    }

    @Override
    public void deleteBySituationFinanciereId(Long idSituationFinanciere) {
        try {
            factureService.deleteBySituationFinanciereId(idSituationFinanciere);
        } catch (DaoException e) {
            System.err.println("Erreur lors de la suppression des factures par ID de situation financière : " + e.getMessage());
        }
    }

    // Getter et Setter pour l'injection de dépendance
    public FactureService getFactureService() {
        return factureService;
    }

    public void setFactureService(FactureService factureService) {
        this.factureService = factureService;
    }

    @Override
    public void showMainView() {

    }
}

