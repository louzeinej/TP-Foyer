package tn.esprit.tpfoyer.Controllers;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Chambre;
import tn.esprit.tpfoyer.Services.IChambreServices;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Chambre")
@Tag(name="Gestion Chambre")
public class ChambreRestController
{
    @Autowired
    private IChambreServices chambreServices;

    @Operation(description = "Ajouter une Chambre")
    @PostMapping("/Add-Chambre")
    Chambre addChambre(@RequestBody Chambre chambre)
    {return chambreServices.AjouterChambre(chambre);}

    @Operation(description = "Afficher tout les Chambre")
    @GetMapping("/Get-All-Chambres")
    List<Chambre> getAllChambres()
    {return chambreServices.AfficherListeChambres();}

    @Operation(description = "Afficher une Chambre selon ID")
    @GetMapping("/Get-Chambre-By-Id/{idC}")
    Chambre getChambreById(@PathVariable("idC") long idChambre)
    {return chambreServices.AfficherChambreSelonID(idChambre);}

    @Operation(description = "Modofier une Chambre")
    @PutMapping("/Update-Chambre")
    Chambre updateChambre(@RequestBody Chambre chambre)
    {return chambreServices.ModifierChambre(chambre);}

    @Operation(description = "Supprimer une Chambre")
    @DeleteMapping("/Delete-Chambre/{idC}")
    void deleteChambre(@PathVariable("idC") long idChambre)
    {chambreServices.SupprimerChambre(idChambre);}
}
