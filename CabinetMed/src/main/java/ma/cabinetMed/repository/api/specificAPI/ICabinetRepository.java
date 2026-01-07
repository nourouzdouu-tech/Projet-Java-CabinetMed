package ma.cabinetMed.repository.api.specificAPI;

import ma.cabinetMed.model.Cabinet;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.IDao;

public interface ICabinetRepository extends IDao<Cabinet, Long> {
    Cabinet findByNom(String nom) throws DaoException;
}