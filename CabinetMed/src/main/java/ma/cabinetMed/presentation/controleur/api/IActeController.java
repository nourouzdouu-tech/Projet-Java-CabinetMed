package ma.cabinetMed.presentation.controleur.api;

import ma.cabinetMed.model.Acte;
import ma.cabinetMed.presentation.controleur.IEntityController;

import java.util.List;

public interface IActeController extends IEntityController<Acte, Long> {


    void showActeDetails(Long idActe);

    void showAllActes();

    void addActe();

    void deleteActe(Long idActe);

    List<Acte> findByCategorie(Long categorieId);
}
