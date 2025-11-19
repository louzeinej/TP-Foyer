package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Etudiant;
import tn.esprit.tpfoyer.Entities.EtudiantDTO;

import java.util.List;

public interface IEtudiantServices
{
    Etudiant AjouterEtudiant(Etudiant etudiant);
    List<Etudiant> AfficherListeEtudiants();
    Etudiant AfficherEtudiantSelonID(long idEtudiant);
    Etudiant ModifierEtudiant(Etudiant etudiant);
    void SupprimerEtudiant(long idEtudiant);

    //DTO manuel
    EtudiantDTO getEtudiantDTO(long idEtudiant);
}





