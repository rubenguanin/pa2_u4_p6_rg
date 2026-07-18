package ec.edu.uce.application.service;

import java.math.BigDecimal;

import ec.edu.uce.application.interceptors.MedirTiempo;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class TransferenciaService {

    @Inject
    private CuentaBancariaService cuentaBancariaService;

    @Inject

    private MailService mailService;
    @Inject

    private AuditoriaService auditoriaService;

    @MedirTiempo
    public String realizarTransferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {

        System.out.println("nombre hilo main" + Thread.currentThread().threadId());

        BigDecimal saldoDestno = this.cuentaBancariaService.agregaMonto(cuentaDestino, monto);
        BigDecimal saldoOrigen = this.cuentaBancariaService.restaMonto(cuentaDestino, monto);

        this.mailService.enviarMail("ra@gmail.com", "asunto", "msj");
        this.auditoriaService.guardar("Auditoria");

        String mensaje = "Se realizo con exito la transferencia, su saldo destino es: "
                + saldoDestno + " su saldo origen es: " + saldoOrigen;

        return mensaje;
    }

    @MedirTiempo

    public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {

        System.out.println("nombre hilo main" + Thread.currentThread().threadId());

        Uni<BigDecimal> saldoDestno = this.cuentaBancariaService.agregaMontoPromesa(cuentaDestino, monto);
        Uni<BigDecimal> saldoOrigen = this.cuentaBancariaService.restaMontoPormesa(cuentaDestino, monto);

        this.mailService.enviarMail("ra@gmail.com", "asunto", "msj");
        this.auditoriaService.guardar("Auditoria");

        Uni.combine().all().unis(saldoDestno, saldoOrigen).asTuple().map(resul -> {
            String mensaje = "Se realizo con exito la transferencia, su saldo destino es: "
                    + resul.getItem1() + " su saldo origen es: " + resul.getItem2();
            System.out.println(mensaje);
            return mensaje;
        }).toString();

        return "Finalizado";
    }

}
