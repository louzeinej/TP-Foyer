package tn.esprit.tpfoyer.Controllers;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.Entities.Bloc;
import tn.esprit.tpfoyer.Entities.BlocDTO;
import tn.esprit.tpfoyer.Services.IBlocServices;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Bloc")
@Tag(name="Gestion Bloc")
public class BlocRestController
{
    @Autowired
    private IBlocServices blocServices;

    @Operation(description = "Ajouter un Bloc")
    @PostMapping("/Add-Bloc")
    Bloc addBloc(@RequestBody Bloc bloc)
    {
        return blocServices.AjouterBloc(bloc);
    }

    @Operation(description = "Afficher tout les Bloc")
    @GetMapping("/Get-All-Blocs")
    List<Bloc> getAllBlocs()
    {
        return blocServices.AfficherListeBloc();
    }

    @Operation(description = "Afficher un Bloc selon ID")
    @GetMapping("/Get-Bloc-By-Id/{idB}")
    BlocDTO getBlocById(@PathVariable("idB") long idBloc)
    {
        return blocServices.AfficherBlocDTO(idBloc);
    }

    @Operation(description = "Modifier un Bloc")
    @PutMapping("/Update-Bloc")
    Bloc updateBloc(@RequestBody Bloc bloc)
    {
        return blocServices.ModifierBloc(bloc);
    }

    @Operation(description = "Supprimer un Bloc")
    @DeleteMapping("/Delete-Bloc/{idB}")
    void deleteBloc(@PathVariable("idB") long idBloc)
    {
        blocServices.SupprimerBloc(idBloc);
    }
}

