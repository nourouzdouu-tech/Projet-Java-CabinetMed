package ma.cabinetMed.presentation.controleur.consoleImpl;

import ma.cabinetMed.model.InterventionMédecin;
import ma.cabinetMed.presentation.controleur.api.InterventionMédecinController;
import ma.cabinetMed.service.api.specificAPI.InterventionMédecinService;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.util.List;

public class InterventionMédecinControllerImpl implements InterventionMédecinController {

    private final InterventionMédecinService interventionMédecinService;

    // Constructeur pour injecter le service
    public InterventionMédecinControllerImpl(InterventionMédecinService interventionMédecinService) {
        this.interventionMédecinService = interventionMédecinService;
    }

    @Override
    public List<InterventionMédecin> findByConsultationId(Long consultationId) {
        try {
            // Appel au service pour récupérer les interventions par ID de consultation
            return interventionMédecinService.findByConsultationId(consultationId);
        } catch (DaoException e) {
            // Gérer l'exception, par exemple en renvoyant un message d'erreur ou une réponse vide
            e.printStackTrace();  // Affichage de l'exception dans la console pour le débogage
            return List.of();  // Retourner une liste vide en cas d'erreur
        }
    }

    @Override
    public void updateNoteMedecin(Long idIntervention, String noteMedecin) {
        try {
            // Appel au service pour mettre à jour la note du médecin dans l'intervention
            interventionMédecinService.updateNoteMedecin(idIntervention, noteMedecin);
        } catch (DaoException e) {
            // Gérer l'exception en renvoyant une erreur spécifique ou un message approprié
            e.printStackTrace();
        }
    }

    @Override
    public void updateActe(Long idIntervention, String acte) {
        try {
            // Appel au service pour mettre à jour l'acte médical de l'intervention
            interventionMédecinService.updateActe(idIntervention, acte);
        } catch (DaoException e) {
            // Gérer l'exception en renvoyant une erreur spécifique ou un message approprié
            e.printStackTrace();
        }
    }

    @Override
    public void updatePrixPatient(Long idIntervention, Double prixPatient) {
        try {
            // Appel au service pour mettre à jour le prix payé par le patient pour l'intervention
            interventionMédecinService.updatePrixPatient(idIntervention, prixPatient);
        } catch (DaoException e) {
            // Gérer l'exception en renvoyant une erreur spécifique ou un message approprié
            e.printStackTrace();
        }
    }

    @Override
    public void deleteByConsultationId(Long consultationId) {
        try {
            // Appel au service pour supprimer les interventions associées à une consultation
            interventionMédecinService.deleteByConsultationId(consultationId);
        } catch (DaoException e) {
            // Gérer l'exception en renvoyant une erreur spécifique ou un message approprié
            e.printStackTrace();
        }
    }
}
