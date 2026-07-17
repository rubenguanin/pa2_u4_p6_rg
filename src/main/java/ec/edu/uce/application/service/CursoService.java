package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Curso;
import ec.edu.uce.infraestructure.repository.CursoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class CursoService {
    @Inject
    private CursoRepositoryImpl cursoRepositoryImpl;

    public List<Curso> buscarTodos() {
        return this.cursoRepositoryImpl.findAll().range(0, 49).list();

    }

    public Curso buscarPorId(Integer id) {
        return this.cursoRepositoryImpl.findById(id);
    }

    public void guardar(Curso curso) {
        this.cursoRepositoryImpl.persist(curso);

    }

    public void eliminar(Integer id) {
        this.cursoRepositoryImpl.delete(this.buscarPorId(id));
    }

    public void actualizar(Curso curso, Integer id) {
        Curso cursoBase = this.buscarPorId(id);
        cursoBase.setCreditos(1);
        cursoBase.setDocente("Yo");
        cursoBase.setJornada("Matutina");
        cursoBase.setModalidad("presencial");
        cursoBase.setNombre("Porg");
    }

}
