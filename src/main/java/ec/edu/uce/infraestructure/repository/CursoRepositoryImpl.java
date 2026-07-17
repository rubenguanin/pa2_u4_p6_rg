package ec.edu.uce.infraestructure.repository;

import ec.edu.uce.domain.model.Curso;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CursoRepositoryImpl implements PanacheRepositoryBase<Curso, Integer> {

}