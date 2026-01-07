package ma.cabinetMed.presentation.controleur.consoleImpl;

import ma.cabinetMed.model.HistoriqueMédicale;
import ma.cabinetMed.model.enums.CategorieHistoriqueMedicale;
import ma.cabinetMed.presentation.controleur.api.IHistoriqueMédicaleController;
import ma.cabinetMed.service.api.specificAPI.HistoriqueMédicaleService;

import java.util.List;

public class HistoriqueMédicaleControllerImpl implements IHistoriqueMédicaleController {

    private final HistoriqueMédicaleService historiqueMédicaleService;

    // Constructeur pour injecter le service
    public HistoriqueMédicaleControllerImpl(HistoriqueMédicaleService historiqueMédicaleService) {
        this.historiqueMédicaleService = historiqueMédicaleService;
    }

    @Override
    public List<HistoriqueMédicale> findByCategorie(CategorieHistoriqueMedicale categorie) {
        try {
            return historiqueMédicaleService.findByCategorie(categorie);
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération des historiques médicaux par catégorie : " + e.getMessage());
            return null;
        }
    }

    @Override
    public void addPatientToHistorique(Long idAntecedent, Long idPatient) {
        try {
            historiqueMédicaleService.addPatientToHistorique(idAntecedent, idPatient);
            System.out.println("Patient ajouté avec succès à l'historique médical.");
        } catch (Exception e) {
            System.err.println("Erreur lors de l'ajout du patient à l'historique médical : " + e.getMessage());
        }
    }

    @Override
    public void removePatientFromHistorique(Long idAntecedent, Long idPatient) {
        try {
            historiqueMédicaleService.removePatientFromHistorique(idAntecedent, idPatient);
            System.out.println("Patient retiré avec succès de l'historique médical.");
        } catch (Exception e) {
            System.err.println("Erreur lors de la suppression du patient de l'historique médical : " + e.getMessage());
        }
    }

    @Override
    public void updateLibelle(Long idAntecedent, String newLibelle) {
        try {
            historiqueMédicaleService.updateLibelle(idAntecedent, newLibelle);
            System.out.println("Libellé mis à jour avec succès.");
        } catch (Exception e) {
            System.err.println("Erreur lors de la mise à jour du libellé de l'historique médical : " + e.getMessage());
        }
    }

    @Override
    public List<Long> getPatientsByHistoriqueId(Long idAntecedent) {
        try {
            return historiqueMédicaleService.getPatientsByHistoriqueId(idAntecedent);
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération des patients associés à l'historique médical : " + e.getMessage());
            return null;
        }
    }

    @Override
    public HistoriqueMédicale findById(Long id) {
        try {
            return historiqueMédicaleService.findById(id);
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération de l'historique médical avec l'ID " + id + " : " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<HistoriqueMédicale> findAll() {
        try {
            return historiqueMédicaleService.findAll(); // Use the correct method name
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération de tous les historiques médicaux : " + e.getMessage());
            return null;
        }
    }


    @Override
    public HistoriqueMédicale save(HistoriqueMédicale newElement) {
        try {
            return historiqueMédicaleService.save(newElement);
        } catch (Exception e) {
            System.err.println("Erreur lors de la sauvegarde de l'historique médical : " + e.getMessage());
            return null;
        }
    }

    @Override
    public void update(HistoriqueMédicale newValuesElement) {
        try {
            historiqueMédicaleService.update(newValuesElement);
            System.out.println("Historique médical mis à jour avec succès.");
        } catch (Exception e) {
            System.err.println("Erreur lors de la mise à jour de l'historique médical : " + e.getMessage());
        }
    }

    @Override
    public void deleteBy(Long identity) {
        try {
            historiqueMédicaleService.deleteBy(identity);
            System.out.println("Historique médical supprimé avec succès.");
        } catch (Exception e) {
            System.err.println("Erreur lors de la suppression de l'historique médical avec l'ID " + identity + " : " + e.getMessage());
        }
    }

    @Override
    public void delete(HistoriqueMédicale element) {
        try {
            historiqueMédicaleService.clone(element);
            System.out.println("Historique médical supprimé avec succès.");
        } catch (Exception e) {
            System.err.println("Erreur lors de la suppression de l'historique médical : " + e.getMessage());
        }
    }

    @Override
    public void showMainView() {
        
    }
}

