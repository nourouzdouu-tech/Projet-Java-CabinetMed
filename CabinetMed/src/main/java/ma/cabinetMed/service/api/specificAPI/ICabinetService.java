package ma.cabinetMed.service.api.specificAPI;

import ma.cabinetMed.model.Cabinet;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.util.List;

public interface ICabinetService {

    Cabinet findById(Long id) throws DaoException;
    List<Cabinet> findAll() throws DaoException;
    Cabinet save(Cabinet cabinet) throws DaoException;
    void update(Cabinet cabinet) throws DaoException;
    void deleteById(Long id) throws DaoException;
    void delete(Cabinet cabinet) throws DaoException;
}