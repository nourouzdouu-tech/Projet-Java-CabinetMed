package ma.cabinetMed.repository.api.specificAPI;

import ma.cabinetMed.model.enums.Sexe;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.IDao;
import ma.cabinetMed.model.Patient;

import java.util.List;

public interface IPatientRepository extends IDao<Patient,Long> {

    Patient findByCIN(String cin)               throws DaoException;
    List<Patient> findByCINLike(String motCle)  throws DaoException;
    List<Patient> findBySexe(Sexe sexe)        throws DaoException;

}
