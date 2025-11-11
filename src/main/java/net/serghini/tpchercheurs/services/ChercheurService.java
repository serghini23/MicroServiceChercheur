package net.serghini.tpchercheurs.services;

import net.serghini.tpchercheurs.dtos.RequestChercheurDto;
import net.serghini.tpchercheurs.dtos.ResponseAllChercheurDto;
import net.serghini.tpchercheurs.dtos.ResponseChercheurDto;

import java.util.List;

public interface ChercheurService {
    public ResponseChercheurDto addChercheur(RequestChercheurDto requestChercheurDto);
    public ResponseChercheurDto getChercheurById ( Long id ) ;
    public List <ResponseAllChercheurDto> getall();
    public ResponseChercheurDto updateChercheur (Long id, RequestChercheurDto requestChercheurDto);
    public void deleteChercheur(Long id);


}
