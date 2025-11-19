package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Foyer;
import java.util.List;

public interface IFoyerServices
{
    Foyer AjouterFoyer(Foyer foyer);
    List<Foyer> AfficherListeFoyers();
    Foyer AfficherFoyerSelonID(long idFoyer);
    Foyer ModifierFoyer(Foyer foyer);
    void SupprimerFoyer(long idFoyer);
}
