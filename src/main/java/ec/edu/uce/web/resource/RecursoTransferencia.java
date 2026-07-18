package ec.edu.uce.web.resource;

import ec.edu.uce.application.service.TransferenciaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/transferencia")
public class RecursoTransferencia {
    @Inject
    private TransferenciaService service;

    @Path("/realizar")
    // Jerarquia: POST PUT DELET Y GET
    @POST

    public String realizarTransferencia(TransferenciaResource transferencia) {

        return this.service.realizarTransferencia(transferencia.getCuentaOrigen(), transferencia.getCuentaDestino(),
                transferencia.getMonto());

    }

    @Path("/realizarReactiva")
    // Jerarquia: POST PUT DELET Y GET
    @POST

    public String realizarTransferenciarReactiva(TransferenciaResource transferencia) {

        return this.service.realizarTransferenciaReactiva(transferencia.getCuentaOrigen(), transferencia.getCuentaDestino(),
                transferencia.getMonto());

    }

   // ./mvnw quarkus:dev

}
