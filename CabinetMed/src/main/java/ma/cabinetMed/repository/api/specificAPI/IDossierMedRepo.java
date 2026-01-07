package ma.cabinetMed.repository.api.specificAPI;

import ma.cabinetMed.model.SituationFinancière;
import ma.cabinetMed.model.enums.StatutPaiement;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.IDao;
import ma.cabinetMed.model.DossierMedical;
import ma.cabinetMed.repository.implementation.OrdonnanceRepositoryRepo;
import ma.cabinetMed.repository.implementation.RendezVousRepo;

public interface IDossierMedRepo
        extends IDao <DossierMedical, Long>
{

    DossierMedical findByPatientId(Long idPatient) throws DaoException;
    void setConsultationRepo(ConsultationRepo consultationRepo);
    void setOrdonnanceRepo(OrdonnanceRepositoryRepo ordonnanceRepo);
    void setRendezVousRepo(RendezVousRepo rendezVousRepo);
    void setSituationFinancièreRepo(SituationFinancièreRepo situationFinancièreRepo);
    void updateSituationFinancière(String numeroDossier, SituationFinancière situationFinanciere) throws DaoException;
    void updateStatutPaiement(String numeroDossier, StatutPaiement statutPaiement) throws DaoException;
    DossierMedical findById(Long identity) throws DaoException;
    void deleteBy(Long identity) throws DaoException;
    void setPatientRepository(IPatientRepository patientRepo);
}
