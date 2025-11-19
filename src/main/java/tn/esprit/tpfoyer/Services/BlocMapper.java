package tn.esprit.tpfoyer.Services;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.tpfoyer.Entities.Bloc;
import tn.esprit.tpfoyer.Entities.BlocDTO;

@Mapper(componentModel = "spring")
public interface BlocMapper
{
    @Mapping(target = "libelle", source = "")
    BlocDTO projetToProjetDTO(Bloc bloc);
}


