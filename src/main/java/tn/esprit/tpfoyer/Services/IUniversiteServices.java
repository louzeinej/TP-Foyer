package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Universite;

import java.util.List;

public interface IUniversiteServices
{
    Universite AjouterUniversite(Universite universite);
    List<Universite> AfficherListeUniversites();
    Universite AfficherUniversiteSelonID(long idUniversite);
    Universite ModifierUniversite(Universite universite);
    void SupprimerUniversite(long idUniversite);



}