package tn.esprit.tpfoyer.Services;


import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.Entities.Bloc;
import tn.esprit.tpfoyer.Entities.BlocDTO;
import tn.esprit.tpfoyer.Repositories.BlocRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class BlocServicesImpl implements IBlocServices
{
    @Autowired
    private BlocRepository blocRepository;
    @Autowired
    private BlocMapper blocMapper;

    @Override
    public Bloc AjouterBloc(Bloc bloc)
    {return blocRepository.save(bloc);}

    @Override
    public List<Bloc> AfficherListeBloc()
    {return blocRepository.findAll();}

    @Override
    public Bloc AfficherBlocSelonID(long idBloc)
    {return blocRepository.findById(idBloc).get();}

    @Override
    public Bloc ModifierBloc(Bloc bloc)
    {return blocRepository.save(bloc);}

    @Override
    public void SupprimerBloc(long idBloc)
    {blocRepository.deleteById(idBloc);}

    @Override
    public BlocDTO AfficherBlocDTO(long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc).get();
        return blocMapper.projetToProjetDTO(bloc);
    }
}
