package tn.esprit.tpfoyer.Controllers;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Reservation;
import tn.esprit.tpfoyer.Services.IReservationServices;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Reservation")
@Tag(name="Gestion Reservation")
public class ReservationRestController
{
    @Autowired
    private IReservationServices reservationServices;

    @Operation(description = "Ajouter une Reservation")
    @PostMapping("/Add-Reservation")
    Reservation addReservation(@RequestBody Reservation reservation)
    {return reservationServices.AjouterReservation(reservation);}

    @Operation(description = "Afficher tout les Reservations")
    @GetMapping("/Get-All-Reservations")
    List<Reservation> getAllReservations()
    {return reservationServices.AfficherListeReservations();}

    @Operation(description = "Afficher une Reservation selon ID")
    @GetMapping("/Get-Reservation-By-Id/{idR}")
    Reservation getReservationById(@PathVariable("idR") long idReservation)
    {return reservationServices.AfficherReservationSelonID(idReservation);}

    @Operation(description = "Modofier une Reservation")
    @PutMapping("/Update-Reservation")
    Reservation updateReservation(@RequestBody Reservation reservation)
    {return reservationServices.ModifierReservation(reservation);}

    @Operation(description = "Supprimer une Reservation")
    @DeleteMapping("/Delete-Reservation/{idR}")
    void deleteReservation(@PathVariable("idR") long idReservation)
    {reservationServices.SupprimerReservation(idReservation);}


}
