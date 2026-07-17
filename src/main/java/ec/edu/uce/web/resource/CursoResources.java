package ec.edu.uce.web.resource;

import java.util.List;

import ec.edu.uce.application.service.CursoService;
import ec.edu.uce.domain.model.Curso;
import ec.edu.uce.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/curso")
public class CursoResources {
    @Inject
    private CursoService cursoService;

    @Path("/porId/{id}")
    @GET
    public Curso buscarPorid(@PathParam("id") Integer id) {
        return this.cursoService.buscarPorId(id);

    }

    @Path("/todos")
    @GET
    public List<Curso> buscarTodos() {
        return this.cursoService.buscarTodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(Curso curso) {
        this.cursoService.guardar(curso);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Curso curso, @PathParam("id") Integer id) {
        this.cursoService.actualizar(curso, id);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id) {
        this.cursoService.eliminar(id);
    }

    // ./mvnw quarkus:dev

}
