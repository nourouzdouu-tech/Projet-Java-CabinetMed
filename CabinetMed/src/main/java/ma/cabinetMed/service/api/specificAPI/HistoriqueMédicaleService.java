package ma.cabinetMed.service.api.specificAPI;
import ma.cabinetMed.model.HistoriqueMédicale;
import ma.cabinetMed.model.enums.CategorieHistoriqueMedicale;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import java.util.List;

public interface HistoriqueMédicaleService {


    List<HistoriqueMédicale> findByCategorie(CategorieHistoriqueMedicale categorie) throws DaoException;


    void addPatientToHistorique(Long idAntecedent, Long idPatient) throws DaoException;


    void removePatientFromHistorique(Long idAntecedent, Long idPatient) throws DaoException;

    void updateLibelle(Long idAntecedent, String newLibelle) throws DaoException;

    List<Long> getPatientsByHistoriqueId(Long idAntecedent) throws DaoException;

    HistoriqueMédicale findById(Long idAntecedent);

    HistoriqueMédicale save(HistoriqueMédicale newElement);

    void update(HistoriqueMédicale newValuesElement);

    List<HistoriqueMédicale> findAll();

    void deleteBy(Long identity);

    void clone(HistoriqueMédicale element);
}
