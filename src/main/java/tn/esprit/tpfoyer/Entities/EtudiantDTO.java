package tn.esprit.tpfoyer.Entities;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@FieldDefaults(level= AccessLevel.PRIVATE)
public class EtudiantDTO
{
    String nomEt;
    String prenomEt;

    public String getNomEt() {return nomEt;}

    public void setNomEt(String nomEt) {this.nomEt = nomEt;}

    public String getPrenomEt() {return prenomEt;}

    public void setPrenomEt(String prenomEt) {this.prenomEt = prenomEt;}
}
