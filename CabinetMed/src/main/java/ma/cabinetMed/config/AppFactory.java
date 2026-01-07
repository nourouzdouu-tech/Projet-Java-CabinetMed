package ma.cabinetMed.config;

import ma.cabinetMed.presentation.controleur.api.IDossierController;
import ma.cabinetMed.presentation.controleur.api.IPatientController;
import ma.cabinetMed.presentation.controleur.api.IUtilisateurController;
import ma.cabinetMed.presentation.controleur.consoleImpl.DossierController;
import ma.cabinetMed.presentation.controleur.consoleImpl.PatientController;
import ma.cabinetMed.presentation.controleur.consoleImpl.UtilisateurController;
import ma.cabinetMed.repository.api.specificAPI.IDossierMedRepo;
import ma.cabinetMed.repository.api.specificAPI.IPatientRepository;
import ma.cabinetMed.repository.api.specificAPI.IUtilisateurRepo;
import ma.cabinetMed.repository.implementation.DossierMedicalRepo;
import ma.cabinetMed.repository.implementation.PatientRepo;
import ma.cabinetMed.repository.implementation.UtilisateurRepo;
import ma.cabinetMed.service.implementation.PatientService;
import ma.cabinetMed.service.implementation.UtilisateurService;

public class AppFactory
{

    static IDossierMedRepo dossierMed;
    static IPatientRepository patientRepo;
    static IUtilisateurRepo utilisateurRepo;

    static PatientService patientService;
    static UtilisateurService utilisateurService;

    static PatientController patientController;
    static UtilisateurController utilisateurController;
    static DossierController dossierController;

    static {
        // Configuration pour Dossier et Patient
        dossierMed = new DossierMedicalRepo();
        patientRepo = new PatientRepo();
        dossierMed.setPatientRepository(patientRepo);

        patientService = new PatientService(patientRepo, dossierMed);

        patientController = new PatientController();
        patientController.setService(patientService);

        dossierController = new DossierController();
        dossierController.setDossierPatientRepo(dossierMed);


        utilisateurRepo = new UtilisateurRepo(); // L'implémentation de IUtilisateurRepo
        utilisateurService = new UtilisateurService(utilisateurRepo); // Service pour gérer les utilisateurs

        utilisateurController = new UtilisateurController(); // Contrôleur pour Utilisateur
        utilisateurController.setService(utilisateurService); // Injection du service dans le contrôleur
    }

    // Méthodes d'accès aux différentes couches

    public static IPatientRepository getPatientRepo() {
        return patientRepo;
    }

    public static IDossierMedRepo getDossierRepo() {
        return dossierMed;
    }

    public static IUtilisateurRepo getUtilisateurRepo() {
        return utilisateurRepo;
    }

    public static IPatientController getPatientController() {
        return patientController;
    }

    public static IDossierController getDossierController() {
        return dossierController;
    }

    public static IUtilisateurController getUtilisateurController() {
        return utilisateurController;
    }

    }


