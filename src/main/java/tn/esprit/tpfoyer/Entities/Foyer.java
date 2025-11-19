package tn.esprit.tpfoyer.Entities;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Set;

@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Foyer
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idFoyer ;
    String nomFoyer ;
    long capaciteFoyer ;
    @OneToOne(mappedBy = "foyer")
    Universite universite;
    @OneToMany(mappedBy = "foyers")
    Set<Bloc>  blocs;
}
