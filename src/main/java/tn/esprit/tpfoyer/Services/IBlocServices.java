package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Bloc;
import tn.esprit.tpfoyer.Entities.BlocDTO;

import java.util.List;

public interface IBlocServices
{
    Bloc AjouterBloc(Bloc bloc);
    List<Bloc> AfficherListeBloc();
    Bloc AfficherBlocSelonID(long idBloc);
    Bloc ModifierBloc(Bloc bloc);
    void SupprimerBloc(long idBloc);

    BlocDTO AfficherBlocDTO(long idBloc);
}


