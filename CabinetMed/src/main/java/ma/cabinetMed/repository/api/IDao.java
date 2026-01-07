package ma.cabinetMed.repository.api;

import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.util.List;

public interface IDao <T ,ID>
{
   List <T> findAll() throws DaoException;
   T findById(ID identity) throws DaoException;
   T save(T newElement) throws DaoException;
   void update(T newValuesElement) throws DaoException;
   void deleteBy(ID identity) throws DaoException;
   void delete(T element) throws DaoException;
}
