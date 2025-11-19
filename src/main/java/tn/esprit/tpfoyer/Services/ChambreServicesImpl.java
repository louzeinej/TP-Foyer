package tn.esprit.tpfoyer.Services;


import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.Entities.Chambre;
import tn.esprit.tpfoyer.Repositories.ChambreRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ChambreServicesImpl  implements IChambreServices
{
    @Autowired
    private ChambreRepository chambreRepository;

    @Override
    public Chambre AjouterChambre(Chambre chambre)
    {
        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> AfficherListeChambres()
    {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre AfficherChambreSelonID(long idChambre)
    {
        return chambreRepository.findById(idChambre).get();
    }

    @Override
    public Chambre ModifierChambre(Chambre chambre)
    {
        return chambreRepository.save(chambre);
    }

    @Override
    public void SupprimerChambre(long idChambre)
    {
        chambreRepository.deleteById(idChambre);
    }
}