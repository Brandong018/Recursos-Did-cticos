package com.educacion.recursos.repositorio;

import com.educacion.recursos.modelo.Recurso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecursoRepositorio extends JpaRepository<Recurso, Long> {
    
    // 1. Filtrar por tipo (Video, Libro, etc.)
    List<Recurso> findByTipo(String tipo);

    // 2. Buscar por título (Conteniendo una palabra, ignorando Mayús/Minús)
    List<Recurso> findByTituloContainingIgnoreCase(String palabra);

    // 3. Contar para las estadísticas (Ejercicio 7)
    long countByTipo(String tipo);
}