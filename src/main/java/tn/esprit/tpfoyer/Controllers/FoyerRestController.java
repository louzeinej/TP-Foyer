package tn.esprit.tpfoyer.Controllers;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Foyer;
import tn.esprit.tpfoyer.Services.IFoyerServices;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Foyer")
@Tag(name="Gestion Foyer")
public class FoyerRestController
{
    @Autowired
    private IFoyerServices foyerServices;

    @Operation(description = "Ajouter un Foyer")
    @PostMapping("/Add-Foyer")
    Foyer addFoyer(@RequestBody Foyer foyer)
    {return foyerServices.AjouterFoyer(foyer);}

    @Operation(description = "Afficher tout les Foyer")
    @GetMapping("/Get-All-Foyers")
    List<Foyer> getAllFoyers()
    {return foyerServices.AfficherListeFoyers();}

    @Operation(description = "Afficher un Foyer selon ID")
    @GetMapping("/Get-Foyer-By-Id/{idF}")
    Foyer getFoyerById(@PathVariable("idF") long idFoyer)
    {return foyerServices.AfficherFoyerSelonID(idFoyer);}

    @Operation(description = "Modofier un Foyer")
    @PutMapping("/Update-Foyer")
    Foyer updateFoyer(@RequestBody Foyer foyer)
    {return foyerServices.ModifierFoyer(foyer);}

    @Operation(description = "Supprimer un Foyer")
    @DeleteMapping("/Delete-Foyer/{idF}")
    void deleteFoyer(@PathVariable("idF") long idFoyer)
    {foyerServices.SupprimerFoyer(idFoyer);}
}
