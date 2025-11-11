package net.serghini.tpchercheurs.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResponseChercheurDto {
    private Long id;
    private String nom;
    private Long idEnseignant;

}
