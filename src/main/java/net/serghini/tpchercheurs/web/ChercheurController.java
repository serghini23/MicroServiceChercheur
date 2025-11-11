package net.serghini.tpchercheurs.web;

import lombok.AllArgsConstructor;
import net.serghini.tpchercheurs.dtos.RequestChercheurDto;
import net.serghini.tpchercheurs.dtos.ResponseAllChercheurDto;
import net.serghini.tpchercheurs.dtos.ResponseChercheurDto;
import net.serghini.tpchercheurs.services.ChercheurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/chercheurs")
@AllArgsConstructor
public class ChercheurController {
    private ChercheurService  chercheurService;
    @GetMapping
    public ResponseEntity<List<ResponseAllChercheurDto>> getCher() {
        return ResponseEntity.ok(chercheurService.getall());

    }
    @GetMapping("{id}")
    public ResponseEntity<ResponseChercheurDto> getchercheurtById(@PathVariable Long id) {
        return ResponseEntity.ok(chercheurService.getChercheurById(id));


    }
    @PostMapping
    public ResponseEntity<ResponseChercheurDto> creatCher(@RequestBody RequestChercheurDto requestChercheurDto) {
        return     ResponseEntity.ok(chercheurService.addChercheur(requestChercheurDto));

    }
    @PutMapping("{id}")
    public ResponseEntity<ResponseChercheurDto> updateCher(@PathVariable Long id, @RequestBody RequestChercheurDto requestChercheurDto) {
        return ResponseEntity.ok(chercheurService.updateChercheur(id, requestChercheurDto));

    }
    @DeleteMapping("{id}")
    public ResponseEntity deletecher(@PathVariable Long id) {
        chercheurService.deleteChercheur(id);
        return ResponseEntity.ok().build();
    }
}
