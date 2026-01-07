package ma.cabinetMed.presentation.controleur.api;
import ma.cabinetMed.model.HistoriqueMédicale;
import ma.cabinetMed.presentation.controleur.IEntityController;
import ma.cabinetMed.model.enums.CategorieHistoriqueMedicale;
import java.util.List;

public interface IHistoriqueMédicaleController extends IEntityController<HistoriqueMédicale, Long> {


    List<HistoriqueMédicale> findByCategorie(CategorieHistoriqueMedicale categorie);


    void addPatientToHistorique(Long idAntecedent, Long idPatient);


    void removePatientFromHistorique(Long idAntecedent, Long idPatient);


    void updateLibelle(Long idAntecedent, String newLibelle);


    List<Long> getPatientsByHistoriqueId(Long idAntecedent);

    HistoriqueMédicale findById(Long id);

    List<HistoriqueMédicale> findAll();

    HistoriqueMédicale save(HistoriqueMédicale newElement);

    void update(HistoriqueMédicale newValuesElement);

    void deleteBy(Long identity);

    void delete(HistoriqueMédicale element);
}
