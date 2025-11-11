package net.serghini.tpchercheurs.repository;

import net.serghini.tpchercheurs.entities.Chercheur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChercheurRepository extends JpaRepository<Chercheur, Long> {
}
