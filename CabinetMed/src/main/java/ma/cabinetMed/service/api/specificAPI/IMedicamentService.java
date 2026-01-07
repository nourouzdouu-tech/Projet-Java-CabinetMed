package ma.cabinetMed.service.api.specificAPI;

import ma.cabinetMed.model.Médicament;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.util.List;

public interface IMedicamentService {

    Médicament findById(Long id) throws DaoException;
    List<Médicament> findAll() throws DaoException;
    Médicament save(Médicament medicament) throws DaoException;
    void update(Médicament medicament) throws DaoException;
    void deleteById(Long id) throws DaoException;
    void delete(Médicament medicament) throws DaoException;
}