package ma.cabinetMed.service.implementation;

import ma.cabinetMed.model.Médicament;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.service.api.specificAPI.IMedicamentService;

import java.util.ArrayList;
import java.util.List;

public class MédicamentService implements IMedicamentService {

    private List<Médicament> medicaments = new ArrayList<>();

    // Simuler une base de données
    @Override
    public Médicament findById(Long id) throws DaoException {
        for (Médicament medicament : medicaments) {
            if (medicament.getId().equals(id)) {
                return medicament;
            }
        }
        throw new DaoException("Médicament non trouvé avec l'ID : " + id);
    }

    @Override
    public List<Médicament> findAll() throws DaoException {
        if (medicaments.isEmpty()) {
            throw new DaoException("Aucun médicament trouvé.");
        }
        return medicaments;
    }

    @Override
    public Médicament save(Médicament medicament) throws DaoException {
        if (medicament == null) {
            throw new DaoException("Le médicament à enregistrer est null.");
        }
        medicaments.add(medicament);
        return medicament;
    }

    @Override
    public void update(Médicament medicament) throws DaoException {
        for (int i = 0; i < medicaments.size(); i++) {
            if (medicaments.get(i).getId().equals(medicament.getId())) {
                medicaments.set(i, medicament);
                return;
            }
        }
        throw new DaoException("Médicament non trouvé pour mise à jour.");
    }

    @Override
    public void deleteById(Long id) throws DaoException {
        Médicament medicament = findById(id);
        medicaments.remove(medicament);
    }

    @Override
    public void delete(Médicament medicament) throws DaoException {
        if (!medicaments.contains(medicament)) {
            throw new DaoException("Le médicament à supprimer n'existe pas.");
        }
        medicaments.remove(medicament);
    }
}

