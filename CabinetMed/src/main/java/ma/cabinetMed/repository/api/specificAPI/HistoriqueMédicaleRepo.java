package ma.cabinetMed.repository.api.specificAPI;

import ma.cabinetMed.model.HistoriqueMédicale;
import ma.cabinetMed.model.enums.CategorieHistoriqueMedicale;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.IDao;

import java.util.List;

public interface HistoriqueMédicaleRepo extends IDao<HistoriqueMédicale, Long> {

    /**
     * Trouve tous les historiques médicales appartenant à une catégorie spécifique.
     *
     * @param categorie La catégorie des historiques médicales.
     * @return La liste des historiques médicales correspondant à la catégorie.
     * @throws DaoException En cas d'erreur lors de la récupération des données.
     */
    List<HistoriqueMédicale> findByCategorie(CategorieHistoriqueMedicale categorie) throws DaoException;

    /**
     * Ajoute un patient à un historique médicale spécifique.
     *
     * @param idAntecedent L'identifiant de l'historique médicale.
     * @param idPatient L'identifiant du patient à ajouter.
     * @throws DaoException En cas d'erreur lors de la mise à jour.
     */
    void addPatientToHistorique(Long idAntecedent, Long idPatient) throws DaoException;

    /**
     * Supprime un patient d'un historique médicale spécifique.
     *
     * @param idAntecedent L'identifiant de l'historique médicale.
     * @param idPatient L'identifiant du patient à supprimer.
     * @throws DaoException En cas d'erreur lors de la mise à jour.
     */
    void removePatientFromHistorique(Long idAntecedent, Long idPatient) throws DaoException;

    /**
     * Met à jour le libellé d'un historique médicale.
     *
     * @param idAntecedent L'identifiant de l'historique médicale.
     * @param newLibelle Le nouveau libellé.
     * @throws DaoException En cas d'erreur lors de la mise à jour.
     */
    void updateLibelle(Long idAntecedent, String newLibelle) throws DaoException;

    /**
     * Récupère tous les patients associés à un historique médicale.
     *
     * @param idAntecedent L'identifiant de l'historique médicale.
     * @return La liste des patients associés.
     * @throws DaoException En cas d'erreur lors de la récupération des données.
     */
    List<Long> getPatientsByHistoriqueId(Long idAntecedent) throws DaoException;
}
