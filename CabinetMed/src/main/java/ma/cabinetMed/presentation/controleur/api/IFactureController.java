package ma.cabinetMed.presentation.controleur.api;

import ma.cabinetMed.model.Facture;
import ma.cabinetMed.model.enums.TypePaiement;
import ma.cabinetMed.presentation.controleur.IEntityController;
import java.time.LocalDate;
import java.util.List;

public interface IFactureController extends IEntityController<Facture, Long> {


    List<Facture> findAll();

    Facture findById(Long id);

    void save(Facture facture);

    void deleteById(Long id);

    Facture findByConsultationId(Long idConsultation);

    List<Facture> findByDateFacturation(LocalDate dateFacturation);

    void updateMontantPaye(Long idFacture, double montantPaye);

    void updateTypePaiement(Long idFacture, TypePaiement typePaiement);


    void deleteBySituationFinanciereId(Long idSituationFinanciere);
}
