package ma.cabinetMed.service.implementation;
import ma.cabinetMed.model.Facture;
import ma.cabinetMed.model.SituationFinancière;
import ma.cabinetMed.repository.api.specificAPI.SituationFinancièreRepo;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.specificAPI.SituationFinancièreRepo;
import ma.cabinetMed.service.api.specificAPI.SituationFinancièreService;
import java.util.List;
import java.util.Optional;

public class SituationFinancièreServiceImpl implements SituationFinancièreService {

    private final SituationFinancièreRepo situationFinancièreRepo;

    // Constructeur avec injection de dépendance
    public SituationFinancièreServiceImpl(SituationFinancièreRepo situationFinancièreRepo) {
        this.situationFinancièreRepo = situationFinancièreRepo;
    }

    @Override
    public SituationFinancière findByDossierMedicalId(Long dossierMedicalId) throws DaoException {
        try {
            return situationFinancièreRepo.findByDossierMedicalId(dossierMedicalId);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération de la situation financière", e);
        }
    }

    @Override
    public void addFacture(Long idSituationFinanciere, Facture facture) throws DaoException {
        try {
            SituationFinancière situationFinancière = situationFinancièreRepo.findById(idSituationFinanciere);

            situationFinancière.getFactures().add(facture);
            double montantRestant = situationFinancière.getMontantGlobalRestant() + facture.getMontantRestant();
            situationFinancière.setMontantGlobalRestant(montantRestant);

            situationFinancièreRepo.save(situationFinancière);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de l'ajout de la facture", e);
        }
    }

    @Override
    public void updateMontantGlobalPaye(Long idSituationFinanciere, Double montantGlobalPaye) throws DaoException {
        try {
            SituationFinancière situationFinancière = situationFinancièreRepo.findById(idSituationFinanciere);

            situationFinancière.setMontantGlobalPaye(montantGlobalPaye);
            situationFinancièreRepo.save(situationFinancière);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la mise à jour du montant global payé", e);
        }
    }

    @Override
    public void updateMontantGlobalRestant(Long idSituationFinanciere, Double montantGlobalRestant) throws DaoException {
        try {
            SituationFinancière situationFinancière = situationFinancièreRepo.findById(idSituationFinanciere);
            situationFinancière.setMontantGlobalRestant(montantGlobalRestant);
            situationFinancièreRepo.save(situationFinancière);
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la mise à jour du montant global restant", e);
        }
    }

    @Override
    public List<Facture> findAllFactures(Long idSituationFinanciere) throws DaoException {
        try {
            SituationFinancière situationFinancière = situationFinancièreRepo.findById(idSituationFinanciere);
            return situationFinancière.getFactures();
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la récupération des factures", e);
        }
    }

    @Override
    public void deleteFacture(Long idSituationFinanciere, Long factureId) throws DaoException {
        try {
            SituationFinancière situationFinancière = situationFinancièreRepo.findById(idSituationFinanciere);
            Optional<Facture> factureToRemove = situationFinancière.getFactures().stream()
                    .filter(f -> f.getIdFacture() == factureId) // Comparaison avec '==' pour les types primitifs
                    .findFirst();


            if (factureToRemove.isPresent()) {
                situationFinancière.getFactures().remove(factureToRemove.get());
                double montantRestant = situationFinancière.getMontantGlobalRestant() - factureToRemove.get().getMontantRestant();
                situationFinancière.setMontantGlobalRestant(montantRestant);
                situationFinancièreRepo.save(situationFinancière);
            } else {
                throw new DaoException("Facture introuvable pour l'ID : " + factureId);
            }
        } catch (Exception e) {
            throw new DaoException("Erreur lors de la suppression de la facture", e);
        }
    }
}
