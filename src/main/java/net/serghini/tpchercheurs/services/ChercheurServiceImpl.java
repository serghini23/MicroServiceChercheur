package net.serghini.tpchercheurs.services;

import feign.FeignException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import net.serghini.tpchercheurs.client.EnseignantClient;
import net.serghini.tpchercheurs.dtos.RequestChercheurDto;
import net.serghini.tpchercheurs.dtos.ResponseAllChercheurDto;
import net.serghini.tpchercheurs.dtos.ResponseChercheurDto;
import net.serghini.tpchercheurs.entities.Chercheur;
import net.serghini.tpchercheurs.mappers.ChercheurMapper;
import net.serghini.tpchercheurs.repository.ChercheurRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@Transactional
@AllArgsConstructor
public class ChercheurServiceImpl implements ChercheurService {
    private ChercheurRepository chercheurRepository;
    private ChercheurMapper  chercheurMapper;
    private EnseignantClient enseignantClient;

    @Override
    public ResponseChercheurDto addChercheur(RequestChercheurDto requestChercheurDto) {
        try {
            enseignantClient.getEnseignantById(requestChercheurDto.getIdEnseignant());
        } catch (FeignException.NotFound nf) {
            throw new IllegalArgumentException("L' enseignant n'existe pas pour l'id fourni");
        }
        Chercheur chercheur = chercheurMapper.Dto_to_entity(requestChercheurDto);
        Chercheur saved = chercheurRepository.save(chercheur);
       return chercheurMapper.entity_to_Dto(saved);
    }

    @Override
    public ResponseChercheurDto getChercheurById(Long id ) {
        Chercheur chercheur =chercheurRepository.findById(id).orElseThrow();
        ResponseChercheurDto request = chercheurMapper.entity_to_Dto(chercheur);

        return  request;
    }

    @Override
    public List<ResponseAllChercheurDto> getall() {
        List<Chercheur> allCher = chercheurRepository.findAll();
        List<ResponseAllChercheurDto> all_cher = new ArrayList<>();
        for (Chercheur c : allCher) {
            all_cher .add(chercheurMapper.to_dto(c));

        }

        return all_cher ;
    }

    @Override
    public ResponseChercheurDto updateChercheur(Long id, RequestChercheurDto requestChercheurDto) {


        Chercheur new_chercheur = chercheurMapper.Dto_to_entity(requestChercheurDto);
        Chercheur chercheur1 = chercheurRepository.findById(id).orElseThrow();
        if (new_chercheur.getNom()!=null)  chercheur1.setNom(new_chercheur.getNom());
        Chercheur saved = chercheurRepository.save(chercheur1);

        return chercheurMapper.entity_to_Dto(saved);
    }




    @Override
    public void deleteChercheur(Long id) {
        chercheurRepository.deleteById(id);

    }}

