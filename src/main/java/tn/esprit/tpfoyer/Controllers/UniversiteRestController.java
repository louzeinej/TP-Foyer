package tn.esprit.tpfoyer.Controllers;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Universite;
import tn.esprit.tpfoyer.Services.IUniversiteServices;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Universite")
@Tag(name="Gestion Universite")
public class UniversiteRestController
{
    @Autowired
    private IUniversiteServices universiteServices;

    @Operation(description = "Ajouter une Universite")
    @PostMapping("/Add-Universite")
    Universite addUniversite(@RequestBody Universite universite)
    {return universiteServices.AjouterUniversite(universite);}

    @Operation(description = "Afficher tout les Universite")
    @GetMapping("/Get-All-Universites")
    List<Universite> getAllUniversites()
    {return universiteServices.AfficherListeUniversites();}

    @Operation(description = "Afficher une Universite selon ID")
    @GetMapping("/Get-Universite-By-Id/{idU}")
    Universite getUniversiteById(@PathVariable("idU") long idUniversite)
    {return universiteServices.AfficherUniversiteSelonID(idUniversite);}

    @Operation(description = "Modofier une Universite")
    @PutMapping("/Update-Universite")
    Universite updateUniversite(@RequestBody Universite universite)
    {return universiteServices.ModifierUniversite(universite);}

    @Operation(description = "Supprimer une Universite")
    @DeleteMapping("/Delete-Universite/{idU}")
    void deleteUniversite(@PathVariable("idU") long idUniversite)
    {universiteServices.SupprimerUniversite(idUniversite);}



}
