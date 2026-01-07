package ma.cabinetMed.service.api.specificAPI;

import ma.cabinetMed.model.PrescriptionMédicale;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.util.List;

public interface IPrescriptionMedicaleService {
    PrescriptionMédicale findById(Long id) throws DaoException;
    List<PrescriptionMédicale> findAll() throws DaoException;
    PrescriptionMédicale save(PrescriptionMédicale prescription) throws DaoException;
    void update(PrescriptionMédicale prescription) throws DaoException;
    void deleteById(Long id) throws DaoException;
    void delete(PrescriptionMédicale prescription) throws DaoException;
}
