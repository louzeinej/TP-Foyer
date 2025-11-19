package tn.esprit.tpfoyer.Controllers;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Etudiant;
import tn.esprit.tpfoyer.Entities.EtudiantDTO;
import tn.esprit.tpfoyer.Services.IEtudiantServices;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Etudiant")
@Tag(name="Gestion Etudiant")
public class EtudiantRestController
{
    @Autowired
    private IEtudiantServices etudiantServices;

    @Operation(description = "Ajouter un Etudiant")
    @PostMapping("/Add-Etudiant")
    Etudiant addEtudiant(@RequestBody Etudiant etudiant)
    {return etudiantServices.AjouterEtudiant(etudiant);}

    @Operation(description = "Afficher tout les Etudiants")
    @GetMapping("/Get-All-Etudiants")
    List<Etudiant> getAllEtudiants()
    {return etudiantServices.AfficherListeEtudiants();}

    // avec DTO manuel
    @Operation(description = "Afficher un Etudiant selon ID")
    @GetMapping("/Get-Etudiant-By-Id/{idE}")
    EtudiantDTO getEtudiantById(@PathVariable("idE") long idEtudiant)
    {return etudiantServices.getEtudiantDTO(idEtudiant);}

    @Operation(description = "Modofier un Etudiant")
    @PutMapping("/Update-Etudiant")
    Etudiant updateEtudiant(@RequestBody Etudiant etudiant)
    {return etudiantServices.ModifierEtudiant(etudiant);}

    @Operation(description = "Supprimer un Etudiant")
    @DeleteMapping("/Delete-Etudiant/{idE}")
    void deleteEtudiant(@PathVariable("idE") long idEtudiant)
    {etudiantServices.SupprimerEtudiant(idEtudiant);}
}

