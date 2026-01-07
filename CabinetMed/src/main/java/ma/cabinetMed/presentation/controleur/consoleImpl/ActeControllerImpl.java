package ma.cabinetMed.presentation.controleur.consoleImpl;

import ma.cabinetMed.model.Acte;
import ma.cabinetMed.presentation.controleur.api.IActeController;
import ma.cabinetMed.service.api.specificAPI.ActeService;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import java.util.List;
import java.util.Scanner;

public class ActeControllerImpl implements IActeController {

    private ActeService acteService;

    @Override
    public void showActeDetails(Long idActe) {
        try {
            Acte acte = acteService.findById(idActe);
            System.out.println("Détails de l'acte :");
            System.out.println("ID : " + acte.getIdActe());
            System.out.println("Libellé : " + acte.getLibelle());
            System.out.println("Prix de base : " + acte.getPrixDeBase());
            System.out.println("Catégorie : " + acte.getCategorie());
        } catch (DaoException e) {
            System.err.println("Erreur lors de la récupération des détails de l'acte : " + e.getMessage());
        }
    }

    @Override
    public void showAllActes() {
        try {
            var actes = acteService.getAll();
            System.out.println("Liste des actes disponibles :");
            actes.forEach(System.out::println);
        } catch (DaoException e) {
            System.err.println("Erreur lors de la récupération des actes : " + e.getMessage());
        }
    }

    @Override
    public void addActe() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Ajout d'un nouvel acte :");

            System.out.print("Libellé : ");
            String libelle = scanner.nextLine();

            System.out.print("Prix de base : ");
            Double prixDeBase = Double.parseDouble(scanner.nextLine());

            System.out.print("Catégorie (choisissez une option valide) : ");
            String categorie = scanner.nextLine();

            Acte acte = new Acte(null, libelle, prixDeBase, Enum.valueOf(ma.cabinetMed.model.enums.CategorieActe.class, categorie.toUpperCase()));
            acteService.save(acte);

            System.out.println("Acte ajouté avec succès !");
        } catch (Exception e) {
            System.err.println("Erreur lors de l'ajout de l'acte : " + e.getMessage());
        }
    }

    @Override
    public void deleteActe(Long idActe) {
        try {
            acteService.deleteById(idActe);
            System.out.println("Acte supprimé avec succès !");
        } catch (DaoException e) {
            System.err.println("Erreur lors de la suppression de l'acte : " + e.getMessage());
        }
    }

    public void setActeService(ActeService acteService) {
        this.acteService = acteService;
    }

    @Override
    public List<Acte> findByCategorie(Long categorieId) {
        return List.of();
    }

    @Override
    public void showMainView() {

    }
}
