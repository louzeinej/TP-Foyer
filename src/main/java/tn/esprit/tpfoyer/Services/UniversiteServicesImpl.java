package tn.esprit.tpfoyer.Services;


import lombok.AllArgsConstructor;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.Entities.Foyer;
import tn.esprit.tpfoyer.Entities.Universite;
import tn.esprit.tpfoyer.Repositories.FoyerRepository;
import tn.esprit.tpfoyer.Repositories.UniversiteRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class UniversiteServicesImpl implements IUniversiteServices
{
    @Autowired
    private UniversiteRepository universiteRepository;
    @Autowired
    private FoyerRepository foyerRepository;

    @Override
    public Universite AjouterUniversite(Universite universite)
    {
        return universiteRepository.save(universite);
    }

    @Override
    public List<Universite> AfficherListeUniversites()
    {
        return universiteRepository.findAll();
    }

    @Override
    public Universite AfficherUniversiteSelonID(long idUniversite)
    {
        return universiteRepository.findById(idUniversite).get();
    }

    @Override
    public Universite ModifierUniversite(Universite universite)
    {
        return universiteRepository.save(universite);
    }

    @Override
    public void SupprimerUniversite(long idUniversite)
    {
        universiteRepository.deleteById(idUniversite);
    }


}
