package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Chambre;
import java.util.List;

public interface IChambreServices
{
    Chambre AjouterChambre(Chambre chambre);
    List<Chambre> AfficherListeChambres();
    Chambre AfficherChambreSelonID(long idChambre);
    Chambre ModifierChambre(Chambre chambre);
    void SupprimerChambre(long idChambre);
}
