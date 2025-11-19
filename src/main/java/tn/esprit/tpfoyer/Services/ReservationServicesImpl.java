package tn.esprit.tpfoyer.Services;


import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.Entities.Etudiant;
import tn.esprit.tpfoyer.Entities.Reservation;
import tn.esprit.tpfoyer.Repositories.EtudiantRepository;
import tn.esprit.tpfoyer.Repositories.ReservationRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServicesImpl implements IReservationServices
{
    @Autowired
    private ReservationRepository reservationRepository;
    @Autowired
    private EtudiantRepository etudiantRepository;

    @Override
    public Reservation AjouterReservation(Reservation reservation)
    {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> AfficherListeReservations()
    {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation AfficherReservationSelonID(long idReservation)
    {
        return reservationRepository.findById(idReservation).get();
    }

    @Override
    public Reservation ModifierReservation(Reservation reservation)
    {
        return reservationRepository.save(reservation);
    }

    @Override
    public void SupprimerReservation(long idReservation)
    {
        reservationRepository.deleteById(idReservation);
    }


}
