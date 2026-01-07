package ma.cabinetMed.service.implementation;

import ma.cabinetMed.model.Cabinet;
import ma.cabinetMed.repository.api.Exceptions.DaoException;
import ma.cabinetMed.service.api.specificAPI.ICabinetService;

import java.util.ArrayList;
import java.util.List;

public class CabinetService implements ICabinetService {

    private List<Cabinet> cabinets = new ArrayList<>();

    @Override
    public Cabinet findById(Long id) throws DaoException {
        for (Cabinet cabinet : cabinets) {
            if (cabinet.getId().equals(id)) {
                return cabinet;
            }
        }
        throw new DaoException("Cabinet non trouvé avec l'ID : " + id);
    }

    @Override
    public List<Cabinet> findAll() throws DaoException {
        if (cabinets.isEmpty()) {
            throw new DaoException("Aucun cabinet trouvé.");
        }
        return cabinets;
    }

    @Override
    public Cabinet save(Cabinet cabinet) throws DaoException {
        if (cabinet == null) {
            throw new DaoException("Le cabinet à enregistrer est null.");
        }
        cabinets.add(cabinet);
        return cabinet;
    }

    @Override
    public void update(Cabinet cabinet) throws DaoException {
        for (int i = 0; i < cabinets.size(); i++) {
            if (cabinets.get(i).getId().equals(cabinet.getId())) {
                cabinets.set(i, cabinet);
                return;
            }
        }
        throw new DaoException("Cabinet non trouvé pour mise à jour.");
    }

    @Override
    public void deleteById(Long id) throws DaoException {
        Cabinet cabinet = findById(id);
        cabinets.remove(cabinet);
    }

    @Override
    public void delete(Cabinet cabinet) throws DaoException {
        if (!cabinets.contains(cabinet)) {
            throw new DaoException("Le cabinet à supprimer n'existe pas.");
        }
        cabinets.remove(cabinet);
    }
}
