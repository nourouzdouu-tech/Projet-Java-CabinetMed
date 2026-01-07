package ma.cabinetMed.repository.api.specificAPI;

import ma.cabinetMed.model.PrescriptionMédicale;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.repository.api.IDao;

import java.util.List;

public interface IPrescriptionMedicaleRepository extends IDao<PrescriptionMédicale, Long> {
    List<PrescriptionMédicale> findByMedicamentId(Long medicamentId) throws DaoException;
    List<PrescriptionMédicale> findByOrdonnanceId(Long ordonnanceId) throws DaoException;
}
