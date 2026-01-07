package ma.cabinetMed.service.api.specificAPI;

import ma.cabinetMed.model.Acte;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import java.util.List;

public interface ActeService {

    Acte findById(Long idActe) throws DaoException;

    Acte findByLibelle(String libelle) throws DaoException;

    List<Acte> getAll() throws DaoException;


    List<Acte> findByCategorie(Long categorieId) throws DaoException;

    void save(Acte acte);

    void deleteById(Long idActe);
}
