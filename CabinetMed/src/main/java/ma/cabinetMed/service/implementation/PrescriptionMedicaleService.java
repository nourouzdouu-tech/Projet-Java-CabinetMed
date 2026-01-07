package ma.cabinetMed.service.implementation;

import ma.cabinetMed.model.PrescriptionMédicale;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.service.api.specificAPI.IPrescriptionMedicaleService;

import java.util.ArrayList;
import java.util.List;

public class PrescriptionMedicaleService  implements IPrescriptionMedicaleService {

    private List<PrescriptionMédicale> prescriptions = new ArrayList<>();

    // Simuler une base de données
    @Override
    public PrescriptionMédicale findById(Long id) throws DaoException {
        for (PrescriptionMédicale prescription : prescriptions) {
            if (prescription.getId().equals(id)) {
                return prescription;
            }
        }
        throw new DaoException("Prescription médicale non trouvée avec l'ID : " + id);
    }

    @Override
    public List<PrescriptionMédicale> findAll() throws DaoException {
        if (prescriptions.isEmpty()) {
            throw new DaoException("Aucune prescription médicale trouvée.");
        }
        return prescriptions;
    }

    @Override
    public PrescriptionMédicale save(PrescriptionMédicale prescription) throws DaoException {
        if (prescription == null) {
            throw new DaoException("La prescription médicale à enregistrer est null.");
        }
        prescriptions.add(prescription);
        return prescription;
    }

    @Override
    public void update(PrescriptionMédicale prescription) throws DaoException {
        for (int i = 0; i < prescriptions.size(); i++) {
            if (prescriptions.get(i).getId().equals(prescription.getId())) {
                prescriptions.set(i, prescription);
                return;
            }
        }
        throw new DaoException("Prescription médicale non trouvée pour mise à jour.");
    }

    @Override
    public void deleteById(Long id) throws DaoException {
        PrescriptionMédicale prescription = findById(id);
        prescriptions.remove(prescription);
    }

    @Override
    public void delete(PrescriptionMédicale prescription) throws DaoException {
        if (!prescriptions.contains(prescription)) {
            throw new DaoException("La prescription médicale à supprimer n'existe pas.");
        }
        prescriptions.remove(prescription);
    }
}
