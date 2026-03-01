package com.educacion.recursos_didacticos.repository;

import com.educacion.recursos_didacticos.model.DidacticResource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DidacticResourceRepository extends JpaRepository<DidacticResource, Long> {
    // Spring Data JPA ya proporciona: save, findAll, findById, deleteById
}
