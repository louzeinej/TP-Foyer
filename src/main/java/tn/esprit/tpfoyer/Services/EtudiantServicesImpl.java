package tn.esprit.tpfoyer.Services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.Entities.Etudiant;
import tn.esprit.tpfoyer.Entities.EtudiantDTO;
import tn.esprit.tpfoyer.Repositories.EtudiantRepository;
import java.util.List;

@Service
@AllArgsConstructor
public class EtudiantServicesImpl implements IEtudiantServices
{
    @Autowired
    private EtudiantRepository etudiantRepository;

    @Override
    public Etudiant AjouterEtudiant(Etudiant etudiant)
    {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public List<Etudiant> AfficherListeEtudiants()
    {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant AfficherEtudiantSelonID(long idEtudiant)
    {
        return etudiantRepository.findById(idEtudiant).get();
    }

    @Override
    public Etudiant ModifierEtudiant(Etudiant etudiant)
    {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public void SupprimerEtudiant(long idEtudiant)
    {
        etudiantRepository.deleteById(idEtudiant);
    }

    //DTO Etudiant manuel
    @Override
    public EtudiantDTO getEtudiantDTO(long idEtudiant) {
        Etudiant etudiant = etudiantRepository.findById(idEtudiant).get();
        // conversion Etudiant -> EtudiantDTO
        return EtudiantDTO(etudiant);
    }
    // Mapping Etudiant et EtudiantDTO
    private EtudiantDTO  EtudiantDTO(Etudiant etudiant)
    {EtudiantDTO  etudiantDTO = new EtudiantDTO();
        etudiantDTO.setNomEt(etudiant.getNomEt());
        etudiantDTO.setPrenomEt(etudiant.getPrenomEt());
        return etudiantDTO;
    }
}
