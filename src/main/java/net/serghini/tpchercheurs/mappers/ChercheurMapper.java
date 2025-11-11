package net.serghini.tpchercheurs.mappers;

import net.serghini.tpchercheurs.dtos.RequestChercheurDto;
import net.serghini.tpchercheurs.dtos.ResponseAllChercheurDto;
import net.serghini.tpchercheurs.dtos.ResponseChercheurDto;
import net.serghini.tpchercheurs.entities.Chercheur;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class ChercheurMapper {

    public Chercheur Dto_to_entity (RequestChercheurDto requestChercheurDto){
        Chercheur chercheur = new Chercheur();
        BeanUtils.copyProperties(requestChercheurDto, chercheur);
        return chercheur;

    }
    public ResponseChercheurDto entity_to_Dto (Chercheur chercheur){
        ResponseChercheurDto  responseChercheurDto = new ResponseChercheurDto();
        BeanUtils.copyProperties(chercheur, responseChercheurDto);
        return responseChercheurDto;
    }
    public ResponseAllChercheurDto  to_dto(Chercheur chercheur){
        ResponseAllChercheurDto  responseChercheurDto = new ResponseAllChercheurDto();
        BeanUtils.copyProperties(chercheur, responseChercheurDto);
        return responseChercheurDto;

    }



}
