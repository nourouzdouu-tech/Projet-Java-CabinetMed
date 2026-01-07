package ma.cabinetMed.repository.api.specificAPI;

import ma.cabinetMed.model.Acte;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.IDao;

import java.util.List;

public interface ActRepo extends IDao<Acte, Long> {

    Acte findByLibelle(String libelle) throws DaoException;
    void setCategorieActRepo(CatégorieActeRepo categorieActeRepo);
    List<Acte> findByCategorie(Long categorieId) throws DaoException;
    void setInterventionMedécinRepo(InterventionMédecinRepo interventionMedecinRepo);

}
