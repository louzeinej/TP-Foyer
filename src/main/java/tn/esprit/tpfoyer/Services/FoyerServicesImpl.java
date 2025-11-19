package tn.esprit.tpfoyer.Services;


import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.Entities.Foyer;
import tn.esprit.tpfoyer.Repositories.FoyerRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class FoyerServicesImpl implements IFoyerServices
{
    @Autowired
    private FoyerRepository foyerRepository;

    @Override
    public Foyer AjouterFoyer(Foyer foyer)
    {
        return foyerRepository.save(foyer);
    }

    @Override
    public List<Foyer> AfficherListeFoyers()
    {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer AfficherFoyerSelonID(long idFoyer)
    {
        return foyerRepository.findById(idFoyer).get();
    }

    @Override
    public Foyer ModifierFoyer(Foyer foyer)
    {
        return foyerRepository.save(foyer);
    }

    @Override
    public void SupprimerFoyer(long idFoyer)
    {
        foyerRepository.deleteById(idFoyer);
    }
}
