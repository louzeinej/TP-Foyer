package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.Entities.Reservation;
import java.util.List;

public interface IReservationServices
{
    Reservation AjouterReservation(Reservation reservation);
    List<Reservation> AfficherListeReservations();
    Reservation AfficherReservationSelonID(long idReservation);
    Reservation ModifierReservation(Reservation reservation);
    void SupprimerReservation(long idReservation);

}
