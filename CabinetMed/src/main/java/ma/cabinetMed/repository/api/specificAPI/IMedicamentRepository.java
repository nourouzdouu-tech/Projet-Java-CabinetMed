package ma.cabinetMed.repository.api.specificAPI;


import ma.cabinetMed.model.Médicament;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.IDao;

import java.util.List;

public interface IMedicamentRepository extends IDao<Médicament, Long> {
        Médicament findByNom(String nom) throws DaoException;
        List<Médicament> findByType(String type) throws DaoException;
    }

